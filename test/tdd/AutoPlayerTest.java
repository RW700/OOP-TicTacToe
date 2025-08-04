package tdd;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import org.junit.Test;

import java.util.ArrayList;

/**
 * Unit tests for the AutoPlayer class in a Tic-Tac-Toe game.
 */
public class AutoPlayerTest {

    private TicTacToe ticTacToe;
    private Board board;
    private Player player1;
    private Player player2;

    /**
     * Resets the values for player1, player2, ticTacToe, and board.
     */
    private void resetVals() {
        player1 = new AutoPlayer("PLAYER-X", 1, 'X');
        player2 = new AutoPlayer("PLAYER-O", 2, 'O');
        ticTacToe = new TicTacToe(player1, player2); // Use=ing constructor with players for testing
        board = new Board(3); // Default board size for testing
    }

    private ArrayList<Integer> getAvailableMoves() {
        ArrayList<Integer> availablePositions = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            if (board.isValidPosition(String.valueOf(i))) {
                availablePositions.add(i);
            }
        }
        return availablePositions;
    }

    /**
     * Tests the move method of AutoPlayer to ensure it selects a valid position.
     */
    @Test
    public void autoPlayerMoveTest() {

        // test 1: AutoPlayer X makes a move
        resetVals();
        board.placeTheMove('X', 1); // |X| | |
        board.placeTheMove('O', 2); // |X|O| |

        int t1OldSize = getAvailableMoves().size();
        player1.move(board); // AutoPlayer X makes a move
        int t1NewSize = getAvailableMoves().size();
        assertNotEquals(t1OldSize, t1NewSize);

        // test 2: AutoPlayer O makes a move
        resetVals();
        // let's make 8 moves to nearly fill the board
        player1.move(board); // AutoPlayer X makes a move
        player2.move(board); // AutoPlayer O makes a move
        player1.move(board); // AutoPlayer X makes a move
        player2.move(board); // AutoPlayer O makes a move
        player1.move(board); // AutoPlayer X makes a move
        player2.move(board); // AutoPlayer O makes a move
        player1.move(board); // AutoPlayer X makes a move
        player2.move(board); // AutoPlayer O makes a move
        int t2OldSize = getAvailableMoves().size();
        player2.move(board);
        int t2NewSize = getAvailableMoves().size();
        assertNotEquals(t2OldSize, t2NewSize);

        // test 3: AutoPlayer X tries to make a move when the board is full
        int t3OldSize = getAvailableMoves().size();
        player1.move(board); // AutoPlayer X should not be able to move
        int t3NewSize = getAvailableMoves().size();
        assertEquals(t3OldSize, t3NewSize); // No change in available moves since the board is full
    }


}
