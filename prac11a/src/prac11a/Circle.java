package prac11a;

import java.awt.Graphics;

class Circle extends Shape{
   double x, y, radius;
   public Circle(double x, double y, double radius) {
   }
   
   public double calculateArea() {
      return Math.PI*radius*radius;
   }
   
   public void draw(Graphics g) {
      g.drawOval((int)x, (int)y, (int)radius*2, (int)radius*2);
   }
}

