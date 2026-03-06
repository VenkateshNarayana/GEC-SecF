package inheritance;

public class EquilateralTriangle extends Shape {
    EquilateralTriangle(float side) {
        super(side);
    }

    public void area() {
        double area = java.lang.Math.sqrt(3) / 4.0f * java.lang.Math.pow(this.length, 2);
        System.out.println("Area of Equilateral Triangle=" + area);
    }

    @Override
    public void perimeter() {
        System.out.println("Perimeter of Equilateral Triangle =" + 3 * this.length);
    }
}
