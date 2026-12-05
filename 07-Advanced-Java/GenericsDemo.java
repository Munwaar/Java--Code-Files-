public class GenericsDemo {

    // Generic class
    static class Box<T> {

        private T value;

        void setValue(T value) {
            this.value = value;
        }

        T getValue() {
            return value;
        }
    }

    public static void main(String[] args) {

        // Integer Box
        Box<Integer> intBox = new Box<>();
        intBox.setValue(100);

        // String Box
        Box<String> stringBox = new Box<>();
        stringBox.setValue("Hello Java");

        // Double Box
        Box<Double> doubleBox = new Box<>();
        doubleBox.setValue(25.5);

        System.out.println("Integer: " + intBox.getValue());
        System.out.println("String: " + stringBox.getValue());
        System.out.println("Double: " + doubleBox.getValue());
    }
}
