package prac11a;

import java.awt.Graphics;

class Square extends Shape {

   double x, y, side;
   
   
   public Square(double x, double y, double side) {
   }
   
   public void draw(Graphics g) {
      g.drawRect((int)x, (int)y, (int)side, (int)side);
   }
   public double calculateArea() {
      return side*side;
   }
}

