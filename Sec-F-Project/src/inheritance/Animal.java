package inheritance;

public class Animal {
    String name;

    Animal() {
        this.name = "Animal";
    }

    void eat() {
        System.out.println("\n" + this.name + " is eating");
    }
}
