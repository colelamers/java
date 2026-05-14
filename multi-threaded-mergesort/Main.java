import java.io.File;
import java.util.Arrays;
import java.util.Random;

public class Main {
    private static final Random RAND = new Random(42);

    public static void main(String[] args) throws Exception {
        int[] arraySizes = {
                2000000,
                4000000,
                8000000,
                16000000,
                32000000,
                64000000,
                128000000,
                256000000,
                512000000
        };

        int[] threads = {1, 2, 4, 8, 16, 32, 64};

        for (int size : arraySizes) {
            String filename = "data_" + size + ".txt";
            File file = new File(filename);

            System.out.printf("%n=== Array Size: %d\n", size);

            // Generate random array once and save to file
            if (!file.exists()) {
                System.out.printf("***Generating and saving array of size %d\n", size);
                int[] generated = RandomArray.createRandomArray(size);
                RandomArray.writeArrayToFile(generated, filename);
            }


            for (int t : threads) {
                long totalTime = 0;

                for (int i = 0; i < 3; i++) {
                    int[] randomInts = RandomArray.readArrayFromFile(filename, size);
                    long start = System.currentTimeMillis();
                    sortThreads(randomInts, t);
                    totalTime += (System.currentTimeMillis() - start);
                }

                System.out.printf("Threads: %2d - Avg Time: %4d ms%n", t, totalTime / 3);
            }
        }
    }

    public static void sortThreads(int[] randomInts, int threadCount) throws InterruptedException {
        // So this is basically like a window/chunk of data processed.
        // It's not a sliding window, but it works kinda like that
        // in a way.
        int n = randomInts.length;
        int chunkSize = (n + threadCount - 1) / threadCount;

        // Sort first
        SortingThread[] sorting = new SortingThread[threadCount];
        for (int i = 0; i < threadCount; ++i) {
            int start = i * chunkSize;
            int end = Math.min(start + chunkSize, n);
            sorting[i] = new SortingThread(randomInts, start, end);
            sorting[i].start();
        }

        // Join sorting threads now
        for (SortingThread tSort : sorting) {
            tSort.join();
        }

        int threadedProcesses = threadCount;
        int mergeWindowChunk = chunkSize;

        // After sort, now perform the merging of threads
        while (threadedProcesses > 1) {
            int pairs = threadedProcesses / 2;
            MergerThread[] mergers = new MergerThread[pairs];
            for (int i = 0; i < pairs; ++i) {
                int leftStart = i * 2 * mergeWindowChunk;
                int leftEnd = Math.min(leftStart + mergeWindowChunk, n);
                int rightEnd = Math.min(leftEnd + mergeWindowChunk, n);
                mergers[i] = new MergerThread(randomInts, leftStart, leftEnd, rightEnd);
                mergers[i].start();
            }

            // Join the merge threads
            for (MergerThread merger : mergers) {
                merger.join();
            }

            // Then halve the sorted parts and double chunk size
            // Because we're performing the "conquer" part now. So reduce
            // the amount of merging operations and increase the size
            // of the merged "window" chunk to continue merging on.
            threadedProcesses = threadedProcesses / 2;
            mergeWindowChunk = mergeWindowChunk * 2;
        }
    }
}