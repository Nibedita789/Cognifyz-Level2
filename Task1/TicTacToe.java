import java.util.Scanner;

public class TicTacToe {

    // To clear the board
    public static void clearBoard(char[] board) {
        for (int i = 0; i < 9; i++) {
            board[i] = ' ';
        }
    }

    // To display the board
    public static void showBoard(char[] board) {
        System.out.println();
        System.out.println(" " + board[0] + " | " + board[1] + " | " + board[2]);
        System.out.println("---+---+---");
        System.out.println(" " + board[3] + " | " + board[4] + " | " + board[5]);
        System.out.println("---+---+---");
        System.out.println(" " + board[6] + " | " + board[7] + " | " + board[8]);
        System.out.println();
    }

    // To check if someone has won
    public static boolean checkWinner(char[] b, char ch) {
        // All winning combinations
        int[][] winningCombos = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // Rows
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // Columns
            {0, 4, 8}, {2, 4, 6} // Diagonals
        };

        for (int i = 0; i < winningCombos.length; i++) {
            int a = winningCombos[i][0];
            int c = winningCombos[i][1];
            int d = winningCombos[i][2];
            if (b[a] == ch && b[c] == ch && b[d] == ch) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char[] board = new char[9];
        char currentPlayer = 'X';
        boolean gameOver = false;
        String playAgain;

        do {
            clearBoard(board);
            currentPlayer = 'X';
            gameOver = false;

            System.out.println("Tic Tac Toe Game Started!");
            System.out.println("Cell numbers are like this:");
            System.out.println(" 1 | 2 | 3 ");
            System.out.println("---+---+---");
            System.out.println(" 4 | 5 | 6 ");
            System.out.println("---+---+---");
            System.out.println(" 7 | 8 | 9 ");

            while (gameOver == false) {
                showBoard(board);
                System.out.print("Player " + currentPlayer + " enter your number (1-9): ");
                String typed = input.nextLine();

                int num;
                try {
                    num = Integer.parseInt(typed);
                } catch (Exception e) {
                    System.out.println("Please enter a number, not a letter!");
                    continue;
                }

                if (num < 1 || num > 9) {
                    System.out.println("Enter a number between 1 and 9.");
                    continue;
                }

                if (board[num - 1] != ' ') {
                    System.out.println("This cell is already filled, try another one.");
                    continue;
                }

                board[num - 1] = currentPlayer;

                if (checkWinner(board, currentPlayer)) {
                    showBoard(board);
                    System.out.println("Player " + currentPlayer + " wins! Congratulations!");
                    gameOver = true;
                } else {
                    // Check for draw
                    boolean isFull = true;
                    for (int i = 0; i < 9; i++) {
                        if (board[i] == ' ') {
                            isFull = false;
                        }
                    }
                    if (isFull) {
                        showBoard(board);
                        System.out.println("It is a Draw, no one wins.");
                        gameOver = true;
                    } else {
                        // Change the player
                        if (currentPlayer == 'X') {
                            currentPlayer = 'O';
                        } else {
                            currentPlayer = 'X';
                        }
                    }
                }
            }

            System.out.print("Do you want to play again? (yes/no): ");
            playAgain = input.nextLine();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("Game Over, Bye!");
        input.close();
    }
}
