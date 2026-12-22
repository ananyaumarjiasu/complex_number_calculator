public class Main {
    public static void main(String[] args) {
        Complex a = new Complex(4, 2);
        Complex b = new Complex(1, -1);

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("a + b = " + a.add(b));
        System.out.println("a + 5 = " + a.add(5));
        System.out.println("a - b = " + a.subtract(b));
        System.out.println("a * b = " + a.multiply(b));
        System.out.println("a / b = " + a.divide(b));

        try {
            a.divide(new Complex());
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
