package lab4;

public class ComplexNumber<T extends Number> implements Complex<T> {
    private T real;
    private T imaginary;

    public ComplexNumber(T real, T imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    @Override
    public T getReal() { return real; }

    @Override
    public T getImaginary() { return imaginary; }

    @Override
    public Complex<T> add(Complex<T> other) {
        double r = this.real.doubleValue() + other.getReal().doubleValue();
        double i = this.imaginary.doubleValue() + other.getImaginary().doubleValue();
        return (Complex<T>) new ComplexNumber<Double>(r, i); 
    }

    @Override
    public Complex<T> subtract(Complex<T> other) {
        double r = this.real.doubleValue() - other.getReal().doubleValue();
        double i = this.imaginary.doubleValue() - other.getImaginary().doubleValue();
        return (Complex<T>) new ComplexNumber<Double>(r, i);
    }

    @Override
    public Complex<T> product(Complex<T> other) {
        // (ac-bd) + (ad+bc)i
        double a = this.real.doubleValue();
        double b = this.imaginary.doubleValue();
        double c = other.getReal().doubleValue();
        double d = other.getImaginary().doubleValue();
        
        double newReal = (a * c) - (b * d);
        double newImaginary = (a * d) + (b * c);
        
        return (Complex<T>) new ComplexNumber<Double>(newReal, newImaginary);
    }

    @Override
    public String toString() {
        return real + " + " + imaginary + "i";
    }
    @Override
    public Complex<T> div(Complex<T> other) {
        double a = this.real.doubleValue();
        double b = this.imaginary.doubleValue();
        double c = other.getReal().doubleValue();
        double d = other.getImaginary().doubleValue();

        double denominator = (c * c) + (d * d);
        
        if (denominator == 0) {
            throw new ArithmeticException("Division by zero!");
        }

        double newReal = (a * c + b * d) / denominator;
        double newImaginary = (b * c - a * d) / denominator;

        return (Complex<T>) new ComplexNumber<Double>(newReal, newImaginary);
    }
}