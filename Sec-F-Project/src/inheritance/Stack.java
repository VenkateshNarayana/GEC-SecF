package inheritance;

public final class Stack {
    private final static int MAX = 5;

    public static void greet() {
        // MAX=6;//cannot modify this final variable
        System.out.printf("\nHello Everyone!!!" + MAX);
    }

}
