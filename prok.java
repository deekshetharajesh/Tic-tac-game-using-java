import java.util.Scanner;

class Player {
    private String name;
    private char symbol;

    public Player(String name, char symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    public String getName() { return name; }
    public char getSymbol() { return symbol; }
}

class TicTacToeGame {
    private char[][] board;

    public TicTacToeGame() {
        board = new char[3][3];
        resetBoard();
    }

    public void resetBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    public void displayBoard() {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.println(" " + board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            if (i < 2) System.out.println("---+---+---");
        }
        System.out.println();
    }

    public boolean makeMove(int row, int col, char symbol) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            System.out.println("Invalid position! Try again.");
            return false;
        }
        if (board[row][col] != ' ') {
            System.out.println("That spot is already taken! Try again.");
            return false;
        }
        board[row][col] = symbol;
        return true;
    }

    public boolean checkWinner(char symbol) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol)
                return true;
        }
        for (int i = 0; i < 3; i++) {
            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol)
                return true;
        }
        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol)
            return true;
        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol)
            return true;
        return false;
    }

    public boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') return false;
            }
        }
        return true;
    }
}

public class prok {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TicTacToeGame game = new TicTacToeGame();

        System.out.print("Enter name for Player X: ");
        Player playerX = new Player(sc.nextLine(), 'X');

        System.out.print("Enter name for Player O: ");
        Player playerO = new Player(sc.nextLine(), 'O');

        Player currentPlayer = playerX;
        boolean gameOver = false;

        while (!gameOver) {
            game.displayBoard();
            System.out.println(currentPlayer.getName() + " (" + currentPlayer.getSymbol() + "), enter your move.");
            System.out.print("Row (0-2): ");
            int row = sc.nextInt();
            System.out.print("Column (0-2): ");
            int col = sc.nextInt();

            if (!game.makeMove(row, col, currentPlayer.getSymbol())) {
                continue;
            }

            if (game.checkWinner(currentPlayer.getSymbol())) {
                game.displayBoard();
                System.out.println(currentPlayer.getName() + " wins!");
                gameOver = true;
            } else if (game.isBoardFull()) {
                game.displayBoard();
                System.out.println("It's a draw!");
                gameOver = true;
            } else {
                currentPlayer = (currentPlayer == playerX) ? playerO : playerX;
            }
        }

        System.out.println("\nGame Over. Thanks for playing!");
        sc.close();
    }
}

