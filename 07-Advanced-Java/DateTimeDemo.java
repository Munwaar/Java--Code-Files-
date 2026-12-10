import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimeDemo {

    public static void main(String[] args) {

        // Getting the current date
        LocalDate date = LocalDate.now();

        // Getting the current time
        LocalTime time = LocalTime.now();

        // Getting current date and time
        LocalDateTime dateTime = LocalDateTime.now();

        System.out.println("Current Date: " + date);
        System.out.println("Current Time: " + time);
        System.out.println("Current DateTime: " + dateTime);

        // Creating a custom date
        LocalDate birthday = LocalDate.of(2008, 2, 25);

        System.out.println("Birthday: " + birthday);

        // Adding days
        System.out.println("After 10 Days: " + date.plusDays(10));

        // Formatting date
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        System.out.println(
                "Formatted Date: " + date.format(formatter)
        );
    }
}
