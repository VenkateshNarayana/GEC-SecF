package inheritance;

public class TestingInheritance {
    public static void main(String[] args) {
        // Shape shpObj1 = new Shape();
        // shpObj1.length = 10.0f;
        // shpObj1.breadth = 12.0f;
        // shpObj1.radius = 5.0f;
        // shpObj1.area();
        // shpObj1.perimeter();
        // shpObj1.circumference();

        Rectangle recObj1 = new Rectangle(10.0f, 12.0f);
        // recObj1.length = 10.0f;
        // recObj1.breadth = 12.0f;
        // recObj1.radius = 5.0f;
        recObj1.area();
        recObj1.perimeter();
        recObj1.circumference();

    }

}
