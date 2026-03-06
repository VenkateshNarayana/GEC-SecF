package classesandobjects;

import java.lang.Math;

public class CircleDefault {
    float radius;
    double area;
    double circumference;

    public CircleDefault() {
        radius = 0.0f;
    }

    public CircleDefault(float radius) {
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
