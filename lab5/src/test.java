import javax.swing.JFrame;

public class test {
    public static void main(String[] args) {
    //     mythred t=new mythred();
    //    Thread thread = new Thread(t);
    //    thread.start();
    JFrame f = new JFrame(" bouncing ball");
    Ball ballPanel = new Ball(); 
    f.setContentPane(ballPanel);
    f.setSize(600, 400);
    f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    f.setVisible(true);
    }
}
