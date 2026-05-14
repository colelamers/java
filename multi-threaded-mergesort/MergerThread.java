public class MergerThread extends Thread {
    int[] randomInts;
    int left;
    int mid;
    int right;

    public MergerThread(int[] randomInts, int left, int mid, int right) {
        this.randomInts = randomInts;
        this.left = left;
        this.mid = mid;
        this.right = right;
    }

    // Run because when you perform .start() on a java thread, this
    // is essentially automatically overriden
    public void run() {
        merge(this.randomInts, this.left, this.mid, this.right);
    }

    private static void merge(int[] randomInts, int left, int mid, int right) {
        int[] temp = new int[right - left];
        int iLeft = left;
        int jMid = mid;
        int k = 0;

        // Merge elements from both of the threads in sorted order
        while (iLeft < mid && jMid < right) {
            if (randomInts[iLeft] < randomInts[jMid]){
                temp[k++] = randomInts[iLeft++];
            }
            else{
                temp[k++] = randomInts[jMid++];
            }
        }

        // Copy elements from the left part
        while (iLeft < mid) {
            temp[k++] = randomInts[iLeft++];
        }

        // Then copy the remaining elements from the right part
        while (jMid < right){
            temp[k++] = randomInts[jMid++];
        }

        // And then copy this back into the original array
        // Because it's a thread and java has reference variables
        // we can get away with running this as a void since the
        // reference to the threaded-object-item will be altered.
        System.arraycopy(temp, 0, randomInts, left, temp.length);
    }
}