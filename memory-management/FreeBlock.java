class FreeBlock {
    int start;
    int end;

    FreeBlock(int start, int end) {
        this.start = start;
        this.end = end;
    }

    int size() {
        return end - start;
    }

    public String toString() {
        return start + " " + end;
    }
}