import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamAPIDemo {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
            10, 15, 20, 25, 30, 35, 40
        );

        System.out.println("Original List: " + numbers);

        // Filter even numbers
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        System.out.println("Even Numbers: " + evenNumbers);

        // Square each number
        List<Integer> squares = numbers.stream()
                .map(n -> n * n)
                .collect(Collectors.toList());

        System.out.println("Squares: " + squares);

        // Find numbers greater than 20
        List<Integer> filteredNumbers = numbers.stream()
                .filter(n -> n > 20)
                .collect(Collectors.toList());

        System.out.println("Numbers Above 20: " + filteredNumbers);

        // Calculate sum
        int sum = numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println("Total Sum: " + sum);
    }
}
