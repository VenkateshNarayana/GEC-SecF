package inheritance;

public class TestHierarchical {
    public static void main(String[] args) {
        Dog d1 = new Dog();
        d1.name = "Tummy";
        d1.eat();
        d1.bark();

        Fox f1 = new Fox();
        f1.name = "Foxy";
        f1.eat();
        f1.howl();
    }
}
