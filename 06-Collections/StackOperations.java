import java.util.Stack;

public class StackOperations {

    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        // Adding elements
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Stack: " + stack);

        // Viewing the top element
        System.out.println("Top Element: " + stack.peek());

        // Removing the top element
        System.out.println("Removed: " + stack.pop());

        System.out.println("After Pop: " + stack);

        // Checking whether stack is empty
        System.out.println("Is Empty: " + stack.empty());

        // Searching for an element
        System.out.println("Position of 10: " + stack.search(10));
    }
}
