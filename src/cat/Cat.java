package cat;

import strategy.MeowStrategy;

public class Cat {
    private MeowStrategy meowStrategy;
    public Cat(MeowStrategy meowStrategy) {
        this.meowStrategy = meowStrategy;

    }

    public String performMeow() {
        return meowStrategy.meow();
    }

    public void setMeowStrategy(MeowStrategy meowStrategy) {
        this.meowStrategy = meowStrategy;
    }
}
