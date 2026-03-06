package interfacepack;

public class TestMultipleInheritance {
    public static void main(String[] args) {
        Student sObj = new Student();
        // sObj.code();
        // sObj.teach();
        // sObj.play();
        sObj.greetMessage();

        Coder cObj = new Student();
        // cObj.code();
        // cObj.teach();//this is not possible
        // cObj.play();
        cObj.greetMessage();

        Teacher tObj = new Student();
        // tObj.code();// this is not possible
        // tObj.teach();
        // tObj.play();
        tObj.greetMessage();

    }
}
