package lab4;

public class Main {
    public static void main(String[] args) {
      ComplexNumber<Double> z1 = new ComplexNumber<>(5.0, 3.0); 
        ComplexNumber<Double> z2 = new ComplexNumber<>(2.0, 1.0); 

        Complex<Double> sum = z1.add(z2);
        System.out.println("sum= " + sum);

        Complex<Double> product = z1.product(z2);
        System.out.println("res= " + product);
    }
}