package inheritance;

public abstract class Shape {
    protected float length;
    protected float breadth;
    protected float radius;

    Shape() {
        this.length = this.breadth = this.radius = 0.0f;
    }

    Shape(float radius) {
        this.length = this.radius = radius;
    }

    Shape(float length, float breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public abstract void area();
    // {
    // System.out.println("Oh! I forgot how to calculate area");
    // }

    public void perimeter() {
        System.out.println("Go figure out yourself");
    }

    public void circumference() {
        System.out.println("Sorry! this shape has no implementation for circumference.");
    }
}
