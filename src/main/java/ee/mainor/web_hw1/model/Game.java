package ee.mainor.web_hw1.model;

public class Game {

    private final String id;
    private final int number;
    private int attempts;

    public Game(String id, int number) {
        this.id = id;
        this.number = number;
        this.attempts = 0;
    }

    public String getId() {
        return id;
    }

    public int getNumber() {
        return number;
    }

    public int getAttempts() {
        return attempts;
    }

    public synchronized int increaseAttempts() {
        attempts++;
        return attempts;
    }
}
