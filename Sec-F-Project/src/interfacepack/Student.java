package interfacepack;

public class Student implements Coder, Teacher {
    @Override
    public void teach() {
        System.out.printf("\nStudent is teaching programming");
    }

    @Override
    public void code() {
        System.out.printf("\nStudent is coding programs");
    }

    @Override
    public void play() {
        System.out.printf("\nIt simply doesnt matter who is playing.");
    }

    @Override
    public void greetMessage() {
        // option 1
        // Coder.super.greetMessage();
        // option 2
        // Teacher.super.greetMessage();
        // option 3
        // Coder.super.greetMessage();
        // Teacher.super.greetMessage();

        // option 4
        System.out.println("Welcome to Students club!!!");

    }
}
