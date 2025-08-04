package tdd;

import java.util.Scanner;

/**
 * Represents a player in the game, holding player information and actions.
 */
public class Player {
    private final int id;
    private final String name;
    private final char marker;
    private final Scanner sc;
    private int numberOfWins;

    /**
     * Constructs a Player with the specified name, id, and marker.
     *
     * @param name   the name of the player
     * @param id     the unique identifier for the player
     * @param marker the character representing the player's marker (e.g., 'X' or 'O')
     */
    public Player(String name, int id, char marker) {
        this.id = id;
        this.name = name;
        this.numberOfWins = 0;
        this.marker = marker;
        sc = new Scanner(System.in);
    }

    /**
     * Gets the unique identifier for the player.
     *
     * @return the player's id
     */
    public int getId() {
        return id;
    }

    /**
     * Gets the name of the player.
     *
     * @return the player's name
     */
    public String getName() {
        return this.name;
    }

    /**
     * Gets the character representing the player's marker.
     *
     * @return the player's marker
     */
    public char getMarker() {
        return this.marker;
    }

    /**
     * Gets the Scanner instance used for input.
     *
     * @return the Scanner instance
     */
    public Scanner getSC() {
        return this.sc;
    }

    /**
     * Closes the Scanner instance to release resources.
     */
    public void closeSC() {
        this.sc.close();
    }

    /**
     * Gets the number of wins for the player.
     *
     * @return the number of wins
     */
    public int getNumberOfWins() {
        return this.numberOfWins;
    }

    /**
     * Increments the number of wins for the player by one.
     */
    public void incrementNumberOfWins() {
        this.numberOfWins++;
    }

    /**
     * Resets the number of wins for the player to zero.
     */
    public void resetNumberOfWins() {
        this.numberOfWins = 0;
    }

    /**
     * Prompts the player to make a move on the board.
     *
     * @param board the game board where the player will make a move
     */
    public void move(Board board) {
        String movePos;

        while (true) {
            System.out.println("Player " + this.name + ", please enter your move. (enter a value from 1 - "
                    + board.getBoardSize() * board.getBoardSize() + ")");
            board.print();

            if (sc.hasNextLine()) {
                movePos = sc.nextLine();

                if (!board.isValidPosition(movePos)) {
                    System.out.println("Invalid move. Please try again.");
                } else {
                    break;
                }
            }
        }

        board.placeTheMove(this.marker, Integer.parseInt(movePos));
    }
}
