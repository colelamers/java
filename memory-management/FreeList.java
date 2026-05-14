import java.io.*;
import java.util.*;

public class FreeList {
    private static List<FreeBlock> _freeList = new ArrayList<>();
    private static Map<String, Job> _jobMap = new HashMap<>();
    private static Scanner _scanner = new Scanner(System.in);

    public static void start(){
        loadFreeList();
        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("0: Terminate Application");
            System.out.println("1: Allocate new job");
            System.out.println("2: Deallocate job");
            System.out.println("3: Show Active Jobs");
            System.out.println("4: Show Free Memory");
            System.out.print("Choice: ");
            String choice = _scanner.next();
            _scanner.nextLine();
            switch (choice) {
                case "1":
                    allocateJob();
                    waitPrompt();
                    break;
                case "2":
                    deallocateJob();
                    waitPrompt();
                    break;
                case "3":
                    printCurrentJobs();
                    waitPrompt();
                    break;
                case "4":
                    printFreeList();
                    waitPrompt();
                    break;
                case "0":
                    _scanner.close();
                    return;
                default:
                    System.out.println("\nInvalid choice.");
            }
        }
    }

    private static void loadFreeList() {
        try (BufferedReader br = new BufferedReader(new FileReader("free_memory.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.trim().split(" ");
                Integer start = Integer.parseInt(parts[0]);
                Integer end = Integer.parseInt(parts[1]);
                _freeList.add(new FreeBlock(start, end));
            }
        } catch (IOException e) {
            System.out.println("\nError the reading file.");
            System.exit(1);
        }
    }

    private static void allocateJob() {
        System.out.print("\nEnter the job name: ");
        String name = _scanner.nextLine();

        if (_jobMap.containsKey(name)) {
            System.out.println("\nThat job already exists.");
            return;
        }

        System.out.print("\nEnter the job size: ");
        Integer size = _scanner.nextInt();
        _scanner.nextLine();

        Integer bestIndex = -1;
        Integer bestSize = Integer.MAX_VALUE;

        for (int i = 0; i < _freeList.size(); ++i) {
            FreeBlock block = _freeList.get(i);
            if (block.size() >= size && block.size() < bestSize) {
                bestSize = block.size();
                bestIndex = i;
            }
        }

        if (bestIndex == -1) {
            System.out.println("Error! Not enough memory.");
            return;
        }

        FreeBlock chosen = _freeList.get(bestIndex);
        FreeBlock allocated = new FreeBlock(chosen.start, chosen.start + size);
        _jobMap.put(name, new Job(name, allocated));

        // Update free list
        if (chosen.size() == size) {
            _freeList.remove(bestIndex);
        } else {
            _freeList.set(bestIndex, new FreeBlock(chosen.start + size, chosen.end));
        }

        System.out.println("\nAllocated successfuly.");
    }

    private static void deallocateJob() {
        System.out.print("\nEnter the job name to deallocate: ");
        String name = _scanner.nextLine();

        if (!_jobMap.containsKey(name)) {
            System.out.println("\nJob not found.");
            return;
        }

        Job job = _jobMap.remove(name);
        _freeList.add(job.block);
        mergeFreeList();
        System.out.println("\nDeallocation successful.");
    }

    private static void mergeFreeList() {
        _freeList.sort(Comparator.comparingInt(block -> block.start));

        List<FreeBlock> newList = new ArrayList<>();
        FreeBlock prev = _freeList.get(0);

        for (int i = 1; i < _freeList.size(); ++i) {
            FreeBlock curr = _freeList.get(i);
            if (prev.end == curr.start) {
                prev.end = curr.end;
            } else {
                newList.add(prev);
                prev = curr;
            }
        }
        newList.add(prev);
        _freeList = newList;
    }

    private static void printFreeList() {
        System.out.println("Free Memory Blocks From File:");
        for (FreeBlock block : _freeList) {
            System.out.println(block);
        }
    }

    static void printCurrentJobs() {
        if (_jobMap.isEmpty()) {
            System.out.println("\nNo jobs are currently running.");
            return;
        }

        System.out.println("\nCurrent jobs:");
        for (Map.Entry<String, Job> entry : _jobMap.entrySet()) {
            String jobName = entry.getKey();
            Job job = entry.getValue();
            System.out.println("- " + jobName + ": " + job.block);
        }
    }

    static void waitPrompt() {
        System.out.print("\nPress Enter to continue");
        System.out.println();  // move to next line
        _scanner.nextLine();
    }
}
