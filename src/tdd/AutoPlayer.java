package tdd;

import java.util.ArrayList;
import java.util.Random;

/**
 * Represents an automated player in a game, capable of making moves on the board.
 * This player selects moves randomly from available positions.
 */
public class AutoPlayer extends  Player {
    private ArrayList<Integer> availableMoves;

    /**
     * Constructs an AutoPlayer with the specified name, id, and marker.
     *
     * @param name   the name of the player
     * @param id     the unique identifier for the player
     * @param marker the character representing the player's marker (e.g., 'X' or 'O')
     */
    public AutoPlayer(String name, int id, char marker) {
        super(name, id, marker);
        this.availableMoves = new ArrayList<>();
    }

    /**
     * Makes a move on the board by selecting a random available position.
     *
     * @param board the game board where the move is made
     */
    @Override
    public void move(Board board) {

        this.availableMoves.clear(); // Clear previous moves if any
        // Populate available moves based on the board size
        for (int i = 1; i <= board.getBoardSize() * board.getBoardSize(); i++) {
            if (board.isValidPosition(String.valueOf(i))) {
                this.availableMoves.add(i);
            }
        }


        // Select a random move from available moves

        // if no valid moves just in case - but should be caught beforehand
        if (!this.availableMoves.isEmpty()) {
            Random random = new Random();
            int randomIndex = random.nextInt(this.availableMoves.size());
            int movePosition = this.availableMoves.get(randomIndex);

            while (!board.isValidPosition("" + movePosition)) {
                availableMoves.remove(randomIndex);
                randomIndex = random.nextInt(this.availableMoves.size());
                movePosition = this.availableMoves.get(randomIndex);
            }
            board.placeTheMove(this.getMarker(), movePosition);
            availableMoves.remove(randomIndex);
            board.print();
        } else {
            System.out.println("No valid moves available.");
        }
    }
}
