import java.util.Scanner;

public class TicTacToe {

    // board ko khali karne ke liye
    public static void boardSaafKaro(char[] board) {
        for (int i = 0; i < 9; i++) {
            board[i] = ' ';
        }
    }

    // board dikhane ke liye
    public static void boardDikhao(char[] board) {
        System.out.println();
        System.out.println(" " + board[0] + " | " + board[1] + " | " + board[2]);
        System.out.println("---+---+---");
        System.out.println(" " + board[3] + " | " + board[4] + " | " + board[5]);
        System.out.println("---+---+---");
        System.out.println(" " + board[6] + " | " + board[7] + " | " + board[8]);
        System.out.println();
    }

    // koi jeeta hai kya ye check karne ke liye
    public static boolean koiJeeta(char[] b, char ch) {
        // jeetne wale saare combination
        int[][] jeetWale = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // sidhi lines
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // khadi lines
            {0, 4, 8}, {2, 4, 6} // tedhi lines
        };

        for (int i = 0; i < jeetWale.length; i++) {
            int a = jeetWale[i][0];
            int c = jeetWale[i][1];
            int d = jeetWale[i][2];
            if (b[a] == ch && b[c] == ch && b[d] == ch) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char[] board = new char[9];
        char abhiKaPlayer = 'X';
        boolean khelKhatam = false;
        String dobara;

        do {
            boardSaafKaro(board);
            abhiKaPlayer = 'X';
            khelKhatam = false;

            System.out.println("Tic Tac Toe Game Shuru!");
            System.out.println("Cell number is tarah hai:");
            System.out.println(" 1 | 2 | 3 ");
            System.out.println("---+---+---");
            System.out.println(" 4 | 5 | 6 ");
            System.out.println("---+---+---");
            System.out.println(" 7 | 8 | 9 ");

            while (khelKhatam == false) {
                boardDikhao(board);
                System.out.print("Player " + abhiKaPlayer + " apna number daalo (1-9): ");
                String likha = input.nextLine();

                int num;
                try {
                    num = Integer.parseInt(likha);
                } catch (Exception e) {
                    System.out.println("Are number daalo, akshar nahi!");
                    continue;
                }

                if (num < 1 || num > 9) {
                    System.out.println("1 se 9 ke beech me daalo.");
                    continue;
                }

                if (board[num - 1] != ' ') {
                    System.out.println("Ye wala pehle se bhara hai, dusra try karo.");
                    continue;
                }

                board[num - 1] = abhiKaPlayer;

                if (koiJeeta(board, abhiKaPlayer)) {
                    boardDikhao(board);
                    System.out.println("Player " + abhiKaPlayer + " jeet gaya! Congrats!");
                    khelKhatam = true;
                } else {
                    // check draw hai kya
                    boolean fullHai = true;
                    for (int i = 0; i < 9; i++) {
                        if (board[i] == ' ') {
                            fullHai = false;
                        }
                    }
                    if (fullHai) {
                        boardDikhao(board);
                        System.out.println("Draw ho gaya, koi nahi jeeta.");
                        khelKhatam = true;
                    } else {
                        // player badal do
                        if (abhiKaPlayer == 'X') {
                            abhiKaPlayer = 'O';
                        } else {
                            abhiKaPlayer = 'X';
                        }
                    }
                }
            }

            System.out.print("Dobara khelna hai? (yes/no): ");
            dobara = input.nextLine();

        } while (dobara.equalsIgnoreCase("yes"));

        System.out.println("Game khatam, bye!");
        input.close();
    }
}
