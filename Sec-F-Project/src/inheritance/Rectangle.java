package inheritance;

public class Rectangle extends Shape {

    Rectangle() {
        // this.length = this.breadth = 0;
        super();
    }

    Rectangle(float length, float breadth) {
        // this.length = length;
        // this.breadth = breadth;
        super(length, breadth);
    }

    @Override
    public void area() {
        System.out.println("\nArea of Rectangle" + length * breadth);
    }

    @Override
    public void perimeter() {
        System.out.println("Perimeter of Rectangle" + 2 * (length + breadth));
    }
}
