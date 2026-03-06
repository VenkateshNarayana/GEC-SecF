package inheritance;

public class Dog extends Animal {
    // @Override
    Dog() {
        this.name = "Dog";
    }

    void eat() {
        System.out.println(this.name + " is eating!!!");
    }

    void bark() {
        System.out.println(this.name + " is barking");
    }
}
