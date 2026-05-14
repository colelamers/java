import java.util.Arrays;

public class SortingThread extends Thread {
    int[] randomInts;
    int start;
    int end;

    public SortingThread(int[] randomInts, int start, int end) {
        this.randomInts = randomInts;
        this.start = start;
        this.end = end;
    }

    // Run because when you perform .start() on a java thread, this
    // is essentially automatically overriden
    public void run() {
        Arrays.sort(this.randomInts, this.start, this.end);
    }
}