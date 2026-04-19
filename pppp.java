public class pppp {
    static class Printer {
        public <T extends Number> void printDetails(T value) {
            System.out.println("Number: " + (value.doubleValue() * 3));
        }

        public void printDetails(Object value) {
            System.out.println("Value: " + value);
        }
    }

    public static void main(String[] args) {
        Printer p = new Printer();
        p.printDetails(7);       // Integer -> Number overload
        p.printDetails(3.5);     // Double -> Number overload
        p.printDetails("java"); // String -> Object overload
    }
}