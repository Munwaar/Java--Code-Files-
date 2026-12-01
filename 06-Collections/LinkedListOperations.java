import java.util.LinkedList;

public class LinkedListOperations {

    public static void main(String[] args) {

        LinkedList<String> languages = new LinkedList<>();

        // Adding elements
        languages.add("Java");
        languages.add("Python");
        languages.add("C++");

        System.out.println("Original List: " + languages);

        // Adding elements at beginning and end
        languages.addFirst("C");
        languages.addLast("JavaScript");

        System.out.println("After Adding: " + languages);

        // Accessing elements
        System.out.println("First Element: " + languages.getFirst());
        System.out.println("Last Element: " + languages.getLast());

        // Removing elements
        languages.removeFirst();
        languages.removeLast();

        System.out.println("After Removing: " + languages);

        // Traversing the LinkedList
        System.out.println("All Languages:");

        for (String language : languages) {
            System.out.println(language);
        }

        // Checking size
        System.out.println("List Size: " + languages.size());
    }
}
