package interfacepack;

public interface Teacher {
    void teach(); // abstract method

    void play();

    default void greetMessage() {
        System.out.printf("\nWelcome to Teahers club!!!");
    }
}
