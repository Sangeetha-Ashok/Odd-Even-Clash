package game;

import java.util.Scanner;

public class GameEngine {
    private Board board;
    private Player player1, player2;

    public GameEngine() {
        board = new Board();
    }

    public void start() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name for Player 1 (Odd numbers): ");
        player1 = new Player(sc.nextLine(), true);

        System.out.print("Enter name for Player 2 (Even numbers): ");
        player2 = new Player(sc.nextLine(), false);

        Player currentPlayer = player1;

        while (true) {
            board.display();
            System.out.println(currentPlayer.name + "'s turn (" +
                (currentPlayer.isOdd ? "Odd numbers" : "Even numbers") + ")");

            System.out.print("Enter number: ");
            int num = sc.nextInt();

            if (!currentPlayer.isValidMove(num)) {
                System.out.println("❌ Invalid number! Try again.");
                continue;
            }

            System.out.print("Enter row and column (0-2): ");
            int row = sc.nextInt();
            int col = sc.nextInt();

            if (!board.placeNumber(row, col, num)) {
                System.out.println("❌ Invalid position or number already used! Try again.");
                continue;
            }

            if (board.checkWin()) {
                board.display();
                System.out.println("🎉 " + currentPlayer.name + " WINS!");
                break;
            }

            if (board.isFull()) {
                board.display();
                System.out.println("🤝 It's a DRAW!");
                break;
            }

            // Switch player
            currentPlayer = (currentPlayer == player1) ? player2 : player1;
        }

        sc.close();
    }
}