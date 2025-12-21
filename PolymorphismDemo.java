/*  Name : Sarthak Vijay Fatale
    Batch : S2 | Roll No : 139 | Div : SYCSE-A
    AIM :  Program on operators in Polymorphism
 */

// Parent class
class Shape {
    public void area() {
        System.out.println("Area of Shape");
    }
}

// Child class 1
class Circle extends Shape {
    public void area() {
        System.out.println("Area of Circle = π × r × r");
    }
}

// Child class 2
class Rectangle extends Shape {
    public void area() {
        System.out.println("Area of Rectangle = length × breadth");
    }
}

// Main class
public class PolymorphismDemo {
    public static void main(String[] args) {

        Shape s; // reference of parent class

        s = new Shape();
        s.area();  // calls parent version

        s = new Circle();
        s.area();  // calls Circle's overridden version

        s = new Rectangle();
        s.area();  // calls Rectangle's overridden version
    }
}

/* =================================OUTPUT=============================================================

Area of Shape
Area of Circle = π × r × r
Area of Rectangle = length × breadth

 */