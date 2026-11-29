import java.util.Queue;
import java.util.LinkedList;

public class QueueOperations {

    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();

        // Adding elements
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println("Queue: " + queue);

        // Viewing the first element
        System.out.println("Front Element: " + queue.peek());

        // Removing the first element
        System.out.println("Removed: " + queue.poll());

        System.out.println("After Removal: " + queue);

        // Checking whether queue is empty
        System.out.println("Is Empty: " + queue.isEmpty());

        // Checking queue size
        System.out.println("Queue Size: " + queue.size());
    }
}
