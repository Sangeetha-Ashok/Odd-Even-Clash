package game;

public class Player {
    String name;
    boolean isOdd;  // true = odd player, false = even player

    public Player(String name, boolean isOdd) {
        this.name = name;
        this.isOdd = isOdd;
    }

    public boolean isValidMove(int num) {
        if (isOdd) {
            return num % 2 == 1 && num >= 1 && num <= 9;
        } else {
            return num % 2 == 0 && num >= 2 && num <= 8;
        }
    }
}