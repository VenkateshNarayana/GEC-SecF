import java.lang.Math;

public class Circle {
    public float radius;
    private double area;
    private double circumference;

    public Circle() {
        radius = 0.0f;
    }

    public Circle(float radius) {
        this.radius = radius;
    }

    public void computeArea() {
        area = Math.PI * Math.pow(radius, 2);
        System.out.printf("Area of circle(radius=%.2f):%.2f\n", radius, area);
    }

    public void computeCircumference() {
        circumference = 2 * Math.PI * radius;
        System.out.printf("Circumference of circle(r=%.2f):%.2f", radius, circumference);
    }
}
