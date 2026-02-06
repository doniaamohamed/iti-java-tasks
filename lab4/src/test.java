package lab4;

public class test {
    public static void main(String[] args) {
        test1 t=new test1();
        try {
            t.mymethod(5);   
            t.mymethod(-3);  
        } catch (example1 e) {
            System.out.println( e.getMessage());
        }

        try {
            t.method(4);   
            t.method(7);  
        } catch (example1 e) {
            System.out.println( e.getMessage());
        }

         try {
            t.method1(4);   
            t.method1(17);  
        } catch (example1 e) {
            System.out.println( e.getMessage());
        }
    }
}
