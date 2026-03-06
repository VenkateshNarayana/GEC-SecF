package inheritance;

public class Fox extends Animal {
    Fox() {
        this.name = "Fox";
    }

    // @Override
    void eat() {
        System.out.println(this.name + " IS NOT READY TO EAT!!!");
    }

    void howl() {
        System.out.println(this.name + " is howling fiercly!!!");
    }
}
