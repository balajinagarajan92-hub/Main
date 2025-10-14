package polymorphism;

//Base class
class Shape {
 void draw() {
     System.out.println("Drawing Shape");
 }
}

//Subclass Circle
class Circle extends Shape {
 @Override
 void draw() {
     System.out.println("Drawing Circle");
 }
}

//Subclass Rectangle
class Rectangle extends Shape {
 @Override
 void draw() {
     System.out.println("Drawing Rectangle");
 }
}


public class OverridingExamples {

	public static void main(String[] args)
	{
		Shape shape = new Shape();
        Shape circle = new Circle();      // Upcasting
        Shape rectangle = new Rectangle();// Upcasting

        // Calling draw method
        shape.draw();       // Output: Drawing Shape
        circle.draw();      // Output: Drawing Circle
        rectangle.draw();   // Output: Drawing Rectangle
    }
}