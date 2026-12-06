public class LambdaExpressions {

    // Functional interface
    interface Greeting {
        void sayHello();
    }

    public static void main(String[] args) {

        // Lambda expression
        Greeting greeting = () -> {
            System.out.println("Hello, Java Developer!");
        };

        greeting.sayHello();

        // Lambda with parameters
        interface Calculator {
            int add(int a, int b);
        }

        Calculator addition = (a, b) -> a + b;

        System.out.println("Addition: " + addition.add(10, 20));

        // Lambda with forEach
        java.util.List<String> languages =
                java.util.Arrays.asList("Java", "Python", "C++");

        languages.forEach(language ->
                System.out.println(language));
    }
}
