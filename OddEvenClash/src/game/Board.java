package game;

import java.util.HashSet;
import java.util.Set;

public class Board {
    private int[][] grid;
    private Set<Integer> usedNumbers;

    public Board() {
        grid = new int[3][3];
        usedNumbers = new HashSet<>();
    }

    public boolean placeNumber(int row, int col, int num) {
        if (row < 0 || row >= 3 || col < 0 || col >= 3) return false;
        if (grid[row][col] != 0) return false;
        if (usedNumbers.contains(num)) return false;

        grid[row][col] = num;
        usedNumbers.add(num);
        return true;
    }

    public boolean checkWin() {
        // Check rows
        for (int i = 0; i < 3; i++) {
            if (grid[i][0] + grid[i][1] + grid[i][2] == 15 &&
                grid[i][0] != 0 && grid[i][1] != 0 && grid[i][2] != 0)
                return true;
        }

        // Check columns
        for (int j = 0; j < 3; j++) {
            if (grid[0][j] + grid[1][j] + grid[2][j] == 15 &&
                grid[0][j] != 0 && grid[1][j] != 0 && grid[2][j] != 0)
                return true;
        }

        // Check diagonals
        if (grid[0][0] + grid[1][1] + grid[2][2] == 15 &&
            grid[0][0] != 0 && grid[1][1] != 0 && grid[2][2] != 0)
            return true;

        if (grid[0][2] + grid[1][1] + grid[2][0] == 15 &&
            grid[0][2] != 0 && grid[1][1] != 0 && grid[2][0] != 0)
            return true;

        return false;
    }

    public boolean isFull() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (grid[i][j] == 0)
                    return false;
        return true;
    }

    public void display() {
        System.out.println("Current Board:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grid[i][j] == 0)
                    System.out.print(" * ");
                else
                    System.out.print(" " + grid[i][j] + " ");
            }
            System.out.println();
        }
    }
}