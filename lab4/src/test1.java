package lab4;

public class test1 {
    // public static void main(String[] args) {
    //     test1 t = new test1();
    //     try {
    //         t.method();
    //     } catch (Exception ex) {
    //         ex.printStackTrace();
    //     }
    // }

    // public void method() throws Exception {
    //     mymethod(5);
    // }

    public void mymethod(int n) throws example1 {
        if (n < 0)
            throw new  example1("enter positive num");
        else{
            System.out.println("num is positive");
        }
    }
     public void method(int x) throws example1 {
        if (x%2!=0)
            throw new  example1("enter even num");
        else{
            System.out.println("num is even");
        }
    }
    public void method1(int y) throws example1 {
        if (y>=10)
            throw new  example1("enter num less than 11");
        else{
            System.out.println("num is less than 11");
        }
    }
}
