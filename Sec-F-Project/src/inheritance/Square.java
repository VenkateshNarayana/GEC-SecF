package inheritance;

public class Square extends Shape {
    Square(float length) {
        this.length = length;
    }

    @Override
    public void area() {
        System.out.println("Area of Square = " + (length * length));
    }

    @Override
    public void perimeter() {
        System.out.println("Perimeter of Square = " + 4 * (length));
    }
}
