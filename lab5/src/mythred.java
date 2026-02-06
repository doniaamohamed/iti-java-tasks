import java.awt.Color;
import java.awt.Graphics;
import java.util.Date;
import javax.swing.JPanel;

public class mythred extends JPanel implements Runnable {
    public mythred(){
        this.setBackground(Color.CYAN);
        new Thread(this).start();
    }
    public void paintComponent(Graphics g){
         super.paintComponent(g);
         g.drawString(new Date().toLocaleString(), 100, 100);
    }
    public void run(){
        while (true) {
           try {
                this.repaint();
                Thread.sleep(1000);
            } catch (Exception e) {
                
            }
        }
    }
}
