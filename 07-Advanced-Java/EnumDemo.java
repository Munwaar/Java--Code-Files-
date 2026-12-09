public class EnumDemo {

    // Defining an enum
    enum Status {
        PENDING,
        PROCESSING,
        COMPLETED,
        CANCELLED
    }

    public static void main(String[] args) {

        // Creating an enum variable
        Status orderStatus = Status.PROCESSING;

        System.out.println("Order Status: " + orderStatus);

        // Using enum with switch
        switch (orderStatus) {

            case PENDING:
                System.out.println("Order is waiting");
                break;

            case PROCESSING:
                System.out.println("Order is being processed");
                break;

            case COMPLETED:
                System.out.println("Order completed successfully");
                break;

            case CANCELLED:
                System.out.println("Order was cancelled");
                break;
        }

        // Displaying all enum values
        System.out.println("\nAvailable Status:");

        for (Status status : Status.values()) {
            System.out.println(status);
        }
    }
}
