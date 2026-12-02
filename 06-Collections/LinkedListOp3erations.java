import java.util.LinkedList;

public class LinkedListOperations {

    public static void main(String[] args) {

        LinkedList<String> tasks = new LinkedList<>();

        // Adding elements
        tasks.add("Learn Java");
        tasks.add("Practice DSA");
        tasks.add("Build Projects");

        System.out.println("Original List: " + tasks);

        // Adding at the beginning
        tasks.addFirst("Learn Programming");

        // Adding at the end
        tasks.addLast("Learn Spring Boot");

        System.out.println("After Adding: " + tasks);

        // Accessing elements
        System.out.println("First Task: " + tasks.getFirst());
        System.out.println("Last Task: " + tasks.getLast());

        // Removing elements
        tasks.removeFirst();
        tasks.removeLast();

        System.out.println("After Removal: " + tasks);

        // Traversing the LinkedList
        System.out.println("All Tasks:");

        for (String task : tasks) {
            System.out.println(task);
        }

        System.out.println("Total Tasks: " + tasks.size());
    }
}
