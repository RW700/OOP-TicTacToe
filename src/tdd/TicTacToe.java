package tdd;

import java.util.Scanner;

/**
 * Represents a Tic Tac Toe game, managing players, the board, and game flow.
 */
public final class TicTacToe {
    private static Scanner sc;
    private Player player1 = new Player("PLAYER-X", 1, 'X');
    private Player player2 = new Player("PLAYER-O", 2, 'O');
    private Board board;

    /**
     * Default constructor initializes the game with default players and a scanner.
     */
    public TicTacToe() {
        sc = new Scanner(System.in);
    }

    /**
     * Constructor that allows setting custom players for the game.
     *
     * @param player1 The first player.
     * @param player2 The second player.
     */
    public TicTacToe(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        sc = new Scanner(System.in);
    }

    /**
     * Starts the Tic Tac Toe game.
     */
    public void play() {
        // TODO: DEBUG ALWAYS PRINTING GAMEOVER MESSAGE
        Player currentPlayer = this.player1;
        if (!this.playAgain()) {
            this.gameOver();
            return;
        }

        while (true) {
            currentPlayer.move(this.board);
            if (this.board.checkWin(currentPlayer.getMarker())) {
                this.handleWinner(currentPlayer);
                if (!this.playAgain()) {
                    break;
                }
            } else if (this.board.isFull()) {
                System.out.println("The board is full. It's a tie!");
                if (!this.playAgain()) {
                    break;
                } else {
                    continue;
                }
            }
            currentPlayer = currentPlayer == this.player1 ? this.player2 : this.player1;
        }
        this.gameOver();
    }

    /**
     * Ends the game and prints the results.
     */
    private void gameOver() {
        this.printResults();
        sc.close();
        this.player1.closeSC();
        this.player2.closeSC();
    }

    /**
     * Handles the winner of the game.
     *
     * @param winner The player who won the game.
     */
    private void handleWinner(Player winner) {
        System.out.println(winner.getName() + " has won this round!");
        winner.incrementNumberOfWins();
        this.printResults();
//        this.welcome();
    }

    /**
     * Displays a welcome message to the user.
     */
    private void welcome() {
        System.out.println("Hit \"y/Y\" to start a new game. Or hit any other key to exit.");
    }

    /**
     * Prompts the user for the size of the board and returns it.
     *
     * @return The size of the board as an integer.
     */
    private int getBoardSize() {
        while (true) {
            System.out.print("Please enter your preferred SIZE of the board");
            System.out.println(" (from 3 to 10. 3 -> 3x3; 4 -> 4x4; 10 -> 10x10, etc): ");

            if (sc.hasNextLine()) {
                String userInput = sc.nextLine();
                if (this.verifyBoardSize(userInput)) {
                    return Integer.parseInt(userInput);
                }
            }
        }
    }

    /**
     * Verifies if the provided board size is valid.
     *
     * @param boardSize The size of the board as a string.
     * @return True if the board size is valid, false otherwise.
     */
    private boolean verifyBoardSize(String boardSize) {
        if (boardSize == null || boardSize.isEmpty()) {
            System.out.println("Invalid input. Please enter a number between 3 and 10.");
            return false;
        }
        try {
            int size = Integer.parseInt(boardSize);
            if (size < 3 || size > 10) {
                System.out.println("Invalid input. Please enter a number between 3 and 10.");
                return false;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number between 3 and 10.");
            return false;
        }
        return true;
    }

    /**
     * Prompts the user to play again and resets the board if they choose to continue.
     *
     * @return True if the user wants to play again, false otherwise.
     */
    private boolean playAgain() {
        this.welcome();
        sc = new Scanner((System.in));
        String userDecision = sc.nextLine();

        if (userDecision.equalsIgnoreCase("Y")) {
            int boardSize = this.getBoardSize();
            this.board = new Board(boardSize);
            return true;
        }

        return false;
    }

    /**
     * Prints the results of the game, including the number of wins for each player.
     */
    public void printResults() {
        System.out.println("Player " + this.player1.getName() + " has won: "
                + this.player1.getNumberOfWins() + " time(s).");
        System.out.println("Player " + this.player2.getName() + " has won: "
                + this.player2.getNumberOfWins() + " time(s).");

        if (this.player1.getNumberOfWins() == this.player2.getNumberOfWins()) {
            System.out.println("Its a tie!");
        } else {
            String winner = this.player1.getNumberOfWins()
                    > this.player2.getNumberOfWins() ? this.player1.getName() : this.player2.getName();
            System.out.println("The final winner is: " + winner + "!!!");
        }

        System.out.println();
    }

    /**
     * Handles the winner for testing purposes.
     *
     * @param winner The player who won the game.
     */
    public void handleWinnerTestMethod(Player winner) {
        handleWinner(winner);
    }

    /**
     * Verifies the board size for testing purposes.
     *
     * @param boardSize The size of the board as a string.
     * @return True if the board size is valid, false otherwise.
     */
    public boolean verifyBoardSizeTestMethod(String boardSize) {
        return verifyBoardSize(boardSize);
    }
}
