package lecture02;

public class ComplexOperationsExample {
    

    public static void main(String[] args) {
        // Declaring and initializing variables
        int x = 10;
        int y = 3;
        double doubleVar1 = 5.5;
        double doubleVar2 = 2.2;

        // Arithmetic Operations
        double intResult = (x * y) / (x - y);
        double doubleResult = (doubleVar1 / doubleVar2) + (doubleVar2 * x);

        // Using more complex expressions
        double combinedResult = ((x + doubleVar1) / (y - doubleVar2)) * Math.pow(doubleVar2, 2);

        // Boolean expressions
        boolean comparisonResult = (x * doubleVar1) > (x / doubleVar2);
        boolean complexBoolean = ((x + y) < doubleResult) && (doubleResult != combinedResult);

        // Printing results
        System.out.println("Integer Result: " + intResult);
        System.out.println("Double Result: " + doubleResult);
        System.out.println("Combined Result: " + combinedResult);
        System.out.println("Comparison Result: " + comparisonResult);
        System.out.println("Complex Boolean Result: " + complexBoolean);
    }
}

