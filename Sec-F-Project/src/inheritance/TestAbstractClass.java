package inheritance;

public class TestAbstractClass {
    public static void main(String[] args) {
        // Shape shpObj = new Shape();
        Shape shpObj = new Rectangle();
        shpObj.area();
        Shape shpObj1 = new EquilateralTriangle(5.0f);
        shpObj1.area();

    }
}
