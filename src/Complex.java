public class Complex {
    private final double real, imag;

    // Default constructor: 0 + 0i
    public Complex() {
        this(0, 0);
    }

    public Complex(double real, double imag) {
        this.real = real;
        this.imag = imag;
    }

    public Complex add(Complex other) {
        return new Complex(real + other.real, imag + other.imag);
    }

    // Overloaded: add a real number
    public Complex add(double value) {
        return new Complex(real + value, imag);
    }

    public Complex subtract(Complex other) {
        return new Complex(real - other.real, imag - other.imag);
    }

    public Complex multiply(Complex other) {
        return new Complex(real * other.real - imag * other.imag,
                           real * other.imag + imag * other.real);
    }

    public Complex divide(Complex other) {
        double d = other.real * other.real + other.imag * other.imag;
        if (d == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return new Complex((real * other.real + imag * other.imag) / d,
                           (imag * other.real - real * other.imag) / d);
    }

    @Override
    public String toString() {
        return real + (imag < 0 ? " - " : " + ") + Math.abs(imag) + "i";
    }
}
