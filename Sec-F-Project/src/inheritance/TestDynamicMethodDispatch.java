package inheritance;

public class TestDynamicMethodDispatch {
    public static void main(String[] args) {
        Animal aniObj[] = { new Dog(), new Fox() };
        for (int i = 0; i < aniObj.length; i++) {
            aniObj[i].eat();
        }

    }
}
