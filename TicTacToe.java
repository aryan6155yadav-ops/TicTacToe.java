import java.util.Scanner;

public class TicTacToe {

    // 3x3 2D array representing the board
    static char[][] board = new char[3][3];
    static char currentPlayer = 'X';

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        initBoard();

        System.out.println("=============================");
        System.out.println("       TIC-TAC-TOE v1.0      ");
        System.out.println("=============================");
        System.out.println("  Player 1 = X  |  Player 2 = O");
        System.out.println("  Enter row (0-2) and col (0-2)");
        System.out.println("=============================\n");

        while (true) {
            printBoard();

            System.out.println("\nPlayer " + currentPlayer + "'s turn.");
            int row = -1, col = -1;

            // Input validation
            while (true) {
                System.out.print("Enter row (0-2): ");
                row = scanner.nextInt();
                System.out.print("Enter col (0-2): ");
                col = scanner.nextInt();

                if (row < 0 || row > 2 || col < 0 || col > 2) {
                    System.out.println("  [!] Out of bounds. Try again.");
                } else if (board[row][col] != '-') {
                    System.out.println("  [!] Cell already taken. Try again.");
                } else {
                    break;
                }
            }

            // Place the move
            board[row][col] = currentPlayer;

            // Check win
            if (checkWin(currentPlayer)) {
                printBoard();
                System.out.println("\n  >> Player " + currentPlayer + " WINS! Congratulations! <<\n");
                break;
            }

            // Check draw
            if (checkDraw()) {
                printBoard();
                System.out.println("\n  >> It's a DRAW! Well played both! <<\n");
                break;
            }

            // Switch player
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        System.out.println("  Thanks for playing!");
        scanner.close();
    }

    // ── Initialize board with '-' ──────────────────────────────────
    static void initBoard() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                board[r][c] = '-';
    }

    // ── Print the 3x3 board ───────────────────────────────────────
    static void printBoard() {
        System.out.println("\n     0   1   2");
        System.out.println("   +---+---+---+");
        for (int r = 0; r < 3; r++) {
            System.out.print(" " + r + " |");
            for (int c = 0; c < 3; c++) {
                System.out.print(" " + board[r][c] + " |");
            }
            System.out.println();
            System.out.println("   +---+---+---+");
        }
    }

    // ── Check win condition ───────────────────────────────────────
    // Checks all rows, all columns, and both diagonals
    static boolean checkWin(char player) {

        // Check rows
        for (int r = 0; r < 3; r++) {
            if (board[r][0] == player &&
                board[r][1] == player &&
                board[r][2] == player) {
                return true;
            }
        }

        // Check columns
        for (int c = 0; c < 3; c++) {
            if (board[0][c] == player &&
                board[1][c] == player &&
                board[2][c] == player) {
                return true;
            }
        }

        // Check main diagonal (top-left → bottom-right)
        if (board[0][0] == player &&
            board[1][1] == player &&
            board[2][2] == player) {
            return true;
        }

        // Check anti-diagonal (top-right → bottom-left)
        if (board[0][2] == player &&
            board[1][1] == player &&
            board[2][0] == player) {
            return true;
        }

        return false;
    }

    // ── Check draw condition ──────────────────────────────────────
    // Draw if all 9 cells are filled and no winner
    static boolean checkDraw() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                if (board[r][c] == '-')
                    return false; // Empty cell found — not a draw yet
        return true;
    }
}
