import java.util.ArrayList;
import java.util.Iterator;

public class IteratorDemo {

    public static void main(String[] args) {

        ArrayList<String> languages = new ArrayList<>();

        languages.add("Java");
        languages.add("Python");
        languages.add("C");
        languages.add("JavaScript");

        System.out.println("Original List: " + languages);

        // Creating an Iterator
        Iterator<String> iterator = languages.iterator();

        System.out.println("Traversing Elements:");

        while (iterator.hasNext()) {

            String language = iterator.next();

            System.out.println(language);

            // Removing an element safely
            if (language.equals("Python")) {
                iterator.remove();
            }
        }

        System.out.println("After Removal: " + languages);
    }
}
