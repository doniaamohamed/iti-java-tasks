import javax.swing.JFrame;

public class test2 {
    public static void main(String[] args) {
    //     mythred t=new mythred();
    //    Thread thread = new Thread(t);
    //    thread.start();
    JFrame f = new JFrame("text marquee");
    text clockPanel = new text(); 
    f.setContentPane(clockPanel);
    f.setSize(600, 400);
    f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    f.setVisible(true);
    }
}
