import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {
    //     mythred t=new mythred();
    //    Thread thread = new Thread(t);
    //    thread.start();
    JFrame f = new JFrame("Digital Clock");
    mythred clockPanel = new mythred(); 
    f.setContentPane(clockPanel);
    f.setSize(400, 200);
    f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    f.setVisible(true);
    }
}
