import java.util.Optional;

public class OptionalDemo {

    public static void main(String[] args) {

        // Optional containing a value
        Optional<String> name = Optional.of("Munwaar");

        System.out.println("Name: " + name.get());

        // Optional containing no value
        Optional<String> emptyName = Optional.empty();

        System.out.println("Is Empty: " + emptyName.isEmpty());

        // Providing a default value
        String result = emptyName.orElse("Unknown");

        System.out.println("Result: " + result);

        // Checking whether a value exists
        name.ifPresent(value ->
                System.out.println("Welcome, " + value));

        // Optional.ofNullable()
        String city = null;

        Optional<String> optionalCity =
                Optional.ofNullable(city);

        System.out.println(
                "City: " + optionalCity.orElse("Not Available")
        );
    }
}
