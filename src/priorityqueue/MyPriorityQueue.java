package priorityqueue;

public class MyPriorityQueue {
    private int[] data;
    private int n;

    public MyPriorityQueue(int size) {
        data = new int[size];
        n = 0;
    }

    public boolean isEmpty() {
        return n == 0;
    }

    // time performance of this algorithm is O(n)
    public int remove() {
        int value = data[0];
        // shuffle our array
        for (int i = 1; i < n; i++) {
            data[i - 1] = data[i];
        }
        n--;
        return value;
    }

    // time performance of this algorithm is O(n)
    public void add(int value) {
        if (isEmpty()) {
            data[0] = value;
            n++;
        } else {
            if (n < data.length) {
                int i = 0;
                while (value > data[i] && i < n) {
                    i++;
                }
                for (int j = n - 1; j >= i; j--) {
                    data[j + 1] = data[j];
                }
                data[i] = value;
                n++;
            }
        }
    }


}
