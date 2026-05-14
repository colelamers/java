import java.util.*;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nPick a Program to Run (case insensitive):");
            System.out.println("0: Terminate Application");
            System.out.println("F: Free List");
            System.out.println("P: Page To Table Mapping");
            System.out.println("M: Memory Replacement");
            System.out.print("Choice: ");
            String which = scanner.next();
            scanner.nextLine();
            // Run which job
            switch (which.toUpperCase()) {
                case "0":
                    return;
                case "F":
                    FreeList.start();
                    break;
                case "P":
                    PageTableMap.start();
                    break;
                case "M":
                    MemoryReplacement.start();
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}