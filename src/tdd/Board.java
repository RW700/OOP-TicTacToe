package tdd;

/**
 * Represents a square game board for games like Tic-Tac-Toe.
 * Provides methods to initialize, print, and manipulate the board.
 */
public class Board {
    private int boardSize;
    private char[][] board;

    private int movesPlaces = 0;

    private Board() { }

    /**
     * Constructs a Board with a specified size.
     *
     * @param boardSize the size of the board (number of rows and columns)
     */
    public Board(int boardSize) {
        this.boardSize = boardSize;
        this.setBoard();
    }

    /**
     * Sets the size of the board.
     *
     * @param boardSize the new size of the board
     */
    public void setBoardSize(int boardSize) {
        this.boardSize = boardSize;
    }

    /**
     * Gets the current size of the board.
     *
     * @return the size of the board
     */
    public int getBoardSize() {
        return this.boardSize;
    }

    /**
     * Initializes the board with empty spaces.
     */
    private void setBoard() {
        this.board = new char[this.boardSize][this.boardSize];

        for (int i = 0; i < this.boardSize; ++i) {
            for (int j = 0; j < board[0].length; ++j) {
                board[i][j] = ' ';
            }
        }
    }

    /**
     * Prints the current state of the board.
     */
    public void print() {
        StringBuilder topBottomBoundary = new StringBuilder();

        topBottomBoundary.append("+---".repeat(Math.max(0, this.boardSize)));
        topBottomBoundary.append("+");

        for (char[] row : this.board) {
            System.out.println(topBottomBoundary);

            for (char cell : row) {
                System.out.print("| " + cell + " ");
            }
            System.out.println("|");
        }
        System.out.println(topBottomBoundary);
        System.out.println();
    }

    /**
     * Places a move on the board at the specified position.
     *
     * @param checkMark the character representing the player's move (e.g., 'X' or 'O')
     * @param movePosition the position on the board where the move is made (1-based index)
     */
    public void placeTheMove(char checkMark, int movePosition) {
        int i = (movePosition - 1) / this.board.length;
        int j = (movePosition - 1) % this.board.length;
        this.board[i][j] = checkMark;
        this.movesPlaces++; // Increment the count of moves made
    }

    /**
     * Checks if a player has won the game.
     *
     * @param player the character representing the player's marker (e.g., 'X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWin(char player) {

        boolean rowWin = true, colWin = true, diagWin1 = true, diagWin2 = true;

        // Check rows
        for (int i = 0; i < this.boardSize; i++) {
            rowWin = true;
            colWin = true;

            if (this.board[i][i] != player) {
                diagWin1 = false;
            }
            if (this.board[i][this.boardSize - 1 - i] != player) {
                diagWin2 = false;
            }
            for (int j = 0; j < this.boardSize; j++) {
                if (this.board[i][j] != player) {
                    rowWin = false;
                }
                if (this.board[j][i] != player) {
                    colWin = false;
                }
            }
            if (rowWin || colWin) {
                return true; // Early exit if a win is found
            }
        }
        return rowWin || colWin || diagWin1 || diagWin2;
    }

    /**
     * Checks if a position is valid for a move (ie in range and not occupied).
     *
     * @param position the position to check (1-based index)
     * @return true if the position is valid, false otherwise
     */
    public boolean isValidPosition(String position) {
        // Check if the position is a valid number
        int pos;
        try {
            pos = Integer.parseInt(position);
        } catch (NumberFormatException e) {
            return false; // Not a valid number
        }
        // Check if the position is within the valid range
        if (pos < 1 || pos > this.boardSize * this.boardSize) {
            return false; // Out of range
        }
        // Check if the position is already occupied
        int i = (pos - 1) / this.boardSize;
        int j = (pos - 1) % this.boardSize;
        return this.board[i][j] == ' '; // Valid if the space is empty
    }

    /**
     * Checks if it is the first round of the game (i.e., if all spaces
     * or all spaces but one are empty).
     *
     * @return true if it is the first round, false otherwise
     */
    public boolean isFirstRound() {
        return movesPlaces <= 1; // If no moves or only one move has been made, it's the first round
    }

    /**
     * Checks if the board is full (no empty spaces left).
     *
     * @return true if the board is full, false otherwise
     */
    public boolean isFull() {
        for (int i = 0; i < this.boardSize; i++) {
            for (int j = 0; j < this.boardSize; j++) {
                if (this.board[i][j] == ' ') {
                    return false; // Found an empty space
                }
            }
        }
        return true; // No empty spaces found, board is full
    }
}
