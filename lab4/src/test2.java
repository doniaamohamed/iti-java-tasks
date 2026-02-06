package lab4;

import java.util.ArrayList;

public class test2 {
//     public static void drawRectangles(ArrayList<Rectangle> rectangles) {
//     for (Rectangle r : rectangles) {
//         r.draw();
//     }
// }
// public static void drawCircles(ArrayList<Circle> circles) {
//     for (Circle c : circles) {
//         c.draw();
//     }
// }
public static void drawShapes(ArrayList<? extends shape> shapes) {
   for (shape s : shapes) {
       s.draw();
   }
 }
public static void main(String[] args) {
        ArrayList<Rectangle> rectangles = new ArrayList<>();
        rectangles.add(new Rectangle());
        rectangles.add(new Rectangle());

        ArrayList<shape> shapes = new ArrayList<>();
        shapes.add(new Rectangle());
        shapes.add(new Circle());

        System.out.println("Drawing rectangles:");
        
         drawShapes(rectangles);  

        System.out.println("Drawing all shapes:");
        drawShapes(shapes);
    }
}
