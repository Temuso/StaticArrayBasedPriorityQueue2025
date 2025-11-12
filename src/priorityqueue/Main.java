package priorityqueue;

public class Main {
    public static void main(String[] args) {
        MyPriorityQueue q = new MyPriorityQueue(10);

        q.add(10);
        q.add(11);
        q.add(2);

        while (!q.isEmpty()) {
            System.out.println(q.remove());
        }

    }
}
