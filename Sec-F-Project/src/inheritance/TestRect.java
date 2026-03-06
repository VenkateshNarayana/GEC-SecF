package inheritance;

public class TestRect {
    public static void main(String[] args) {
        Rectangle recObj1 = new Rectangle(10.0f, 5.0f);
        // recObj1.length = 10.0f;
        // recObj1.breadth = 5.0f;
        recObj1.area();
        recObj1.perimeter();
        recObj1.circumference();

        Square sqObj1 = new Square(15.0f);
        sqObj1.area();
        sqObj1.perimeter();
        sqObj1.circumference();
    }
}
