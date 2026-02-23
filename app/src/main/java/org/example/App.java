package org.example;

public class App {
  public static void main(String[] args) {
    Shape c = new Circle(5);
    Shape r = new Rectangle(4, 6);
    Shape s = new Square(5);
    Shape t = new RightTriangle(3, 4);
    Shape iso = new IsoscelesRightTriangle(5);

    System.out.println("Circle area: " + c.getArea());
    System.out.println("Rectangle perimeter: " + r.getPerimeter());
    System.out.println("Square area: " + s.getArea());
    System.out.println("Right Triangle perimeter: " + t.getPerimeter());
    System.out.println("Isosceles right triangle area: " + iso.getArea());
  }
}
