import java.util.PriorityQueue;

public class PriorityQueueDemo {

    public static void main(String[] args) {

        PriorityQueue<Integer> queue = new PriorityQueue<>();

        // Adding elements
        queue.offer(40);
        queue.offer(10);
        queue.offer(30);
        queue.offer(20);

        System.out.println("PriorityQueue: " + queue);

        // Viewing the highest-priority element
        System.out.println("Highest Priority: " + queue.peek());

        // Removing elements according to priority
        System.out.println("Removing Elements:");

        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }

    }
}
