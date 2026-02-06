import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;
public class Ball  extends JPanel implements Runnable{
    int xp=0;
    int yp=0;
    int ballSize = 30;
    int Xspeed=10;
    int Yspeed=10;

     public Ball(){
        this.setBackground(Color.LIGHT_GRAY);
        new Thread(this).start();
    }
    public void paintComponent(Graphics g){
         super.paintComponent(g);
        // g.drawString("donia task", 100, 100);
         g.fillOval(xp,yp,ballSize, ballSize);
        
    }
    public void run(){
        while (true) {
            xp+=Xspeed ;
            yp+=Yspeed;
            if (xp + ballSize >= getWidth() || xp <= 0) {
                Xspeed = -Xspeed; 
            }
            if (yp + ballSize >= getHeight() || yp <= 0) {
                Yspeed = -Yspeed; 
            }
           try {
            //  xp+=Xspeed ;
            // yp+=Yspeed;
            // if (xp + ballSize >= getWidth() || xp <= 0) {
            //     Xspeed = -Xspeed; 
            // }
            // if (yp + ballSize >= getHeight() || yp <= 0) {
            //     Yspeed = -Yspeed; 
            // }
                this.repaint();
                Thread.sleep(30);
            } catch (Exception e) {
                
            }
        }
    }
}
