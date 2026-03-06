public class TestingCircleClass {
    public static void main(String[] args) {
        Circle cirObj1 = new Circle(7.0f);
        Circle cirObj2 = new Circle();
        cirObj2.radius = 5.0f;
        // cirObj1.area = 0;//restricted access by making it private
        cirObj1.computeArea();
        cirObj1.computeCircumference();

        cirObj2.computeArea();
        cirObj2.computeCircumference();

    }
}
