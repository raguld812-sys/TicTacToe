package org.example;

public class ContinuousTurnBasedGameLoop {
    import java.util.Scanner;
    public class TicTacToe {
        static boolean isHumanTurn = true;
        static boolean gameOver = false;
        static char[][] board = {
                {' ', ' ', ' '},
                {' ', ' ', ' '},
                {' ', ' ', ' '}
        };
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            while (!gameOver) {

                printBoard();

                if (isHumanTurn) {
                    System.out.println("Player X turn:");
                    playerMove(sc, 'X');
                } else {
                    System.out.println("Player O turn:");
                    playerMove(sc, 'O');
                }

                if (checkWin()) {
                    printBoard();
                    System.out.println("Game Over! " + (isHumanTurn ? "Player X" : "Player O") + " wins!");
                    gameOver = true;
                } else if (checkDraw()) {
                    printBoard();
                    System.out.println("Game Draw!");
                    gameOver = true;
                } else {
                    isHumanTurn = !isHumanTurn;
                }
            }

            sc.close();
        }

        static void playerMove(Scanner sc, char symbol) {
            int row, col;
            while (true) {
                System.out.print("Enter row (0-2): ");
                row = sc.nextInt();
                System.out.print("Enter col (0-2): ");
                col = sc.nextInt();

                if (board[row][col] == ' ') {
                    board[row][col] = symbol;
                    break;
                } else {
                    System.out.println("Cell already taken. Try again.");
                }
            }
        }

        static boolean checkWin() {
            for (int i = 0; i < 3; i++) {
                if (board[i][0] != ' ' &&
                        board[i][0] == board[i][1] &&
                        board[i][1] == board[i][2])
                    return true;

                if (board[0][i] != ' ' &&
                        board[0][i] == board[1][i] &&
                        board[1][i] == board[2][i])
                    return true;
            }

            if (board[0][0] != ' ' &&
                    board[0][0] == board[1][1] &&
                    board[1][1] == board[2][2])
                return true;

            if (board[0][2] != ' ' &&
                    board[0][2] == board[1][1] &&
                    board[1][1] == board[2][0])
                return true;

            return false;
        }

        static boolean checkDraw() {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == ' ')
                        return false;
                }
            }
            return true;
        }

        static void printBoard() {
            System.out.println("\nBoard:");
            for (int i = 0; i < 3; i++) {
                System.out.println(board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            }
            System.out.println();
        }
    }
}
