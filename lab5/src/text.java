 import java.awt.Color;
import java.awt.Graphics;
//import java.util.Date;
import javax.swing.JPanel;
public class text extends JPanel implements Runnable {
   int xp=0;
    public text(){
        this.setBackground(Color.RED);
        new Thread(this).start();
    }
    public void paintComponent(Graphics g){
         super.paintComponent(g);
         g.drawString("donia task", xp, 100);
        
    }
    public void run(){
        while (true) {
           try {
            xp+=10;
            if (xp > getWidth()) {
                    xp = 0;
                }
                this.repaint();
                Thread.sleep(1000);
            } catch (Exception e) {
                
            }
        }
    }
}


