package interfacepack;

public interface Coder {
    void code(); // abstract method

    void play();

    default void greetMessage() {
        System.out.printf("\nWelcome to Coders club!!!");
    }
}
