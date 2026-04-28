package org.example;

public class ValidUserMove {
}
static boolean isValidMove(int row, int col) {
    if (row >= 0 && row < 3 && col >= 0 && col < 3) {
        return board[row][col] == '-';
    }
    return false;
}

