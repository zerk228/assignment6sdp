import strategy.AngryMeow;
import cat.*;
import strategy.LoudMeow;

public class Main {
    public static void main(String[] args) {
        Cat cat = new Cat(new AngryMeow());

        System.out.println(cat.performMeow());

        cat.setMeowStrategy(new LoudMeow());
        System.out.println(cat.performMeow());

    }
}