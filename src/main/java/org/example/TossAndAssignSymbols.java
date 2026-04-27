package org.example;

public class TossAndAssignSymbols {
    static void TossAndAssignSymbols() {
        Random random = new Random();
        // 0 for Human, 1 for Computer
        int toss = random.nextInt(2);

        if (toss == 0) {
            isHumanTurn = true;
            humanSymbol = 'X';
            computerSymbol = 'O';
        } else {
            isHumanTurn = false;
            humanSymbol = 'O';
            computerSymbol = 'X';
        }
    }
}