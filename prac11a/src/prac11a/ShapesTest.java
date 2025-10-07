package prac11a;

import java.awt.Graphics;

public class ShapesTest {
   public static void main(String args) {
      Shape[] shapes = new Shape[10];
      shapes[0] = new Circle(10.0, 10.0, 5.0);
      shapes[0].move(0, 0);
      shapes[0].calculateArea();
//      shape[0].draw();

      shapes[1] = new Square(10.0, 10.0, 5.0);
      shapes[1].move(0, 0);
      shapes[1].calculateArea();


      
   }
}
