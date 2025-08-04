package tdd;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertEquals;
import org.junit.Test;

/**
 * Unit tests for the TicTacToe game functionality.
 * Tests include checking for winners, handling wins, validating positions,
 * checking if the board is full, and verifying board sizes.
 */
public class TicTacToeTest {

    private TicTacToe ticTacToe;
    private Board board;
    private Player player1;
    private Player player2;

    /**
     * Resets the values for player1, player2, ticTacToe, and board.
     */
    private void resetVals() {
        player1 = new Player("PLAYER-X", 1, 'X');
        player2 = new Player("PLAYER-O", 2, 'O');
        ticTacToe = new TicTacToe(player1, player2); // Use=ing constructor with players for testing
        board = new  Board(3); // Default board size for testing
    }

    /**
     * Tests the checkWin method for various win conditions and no-win scenarios.
     */
    @Test
    public void checkWinnerTest() {
        // Test 1: Horizontal win for X
        resetVals();
        board.placeTheMove('X', 1); // |X| | |
        board.placeTheMove('X', 2); // |X|X| |
        board.placeTheMove('X', 3); // |X|X|X|
        assertTrue(board.checkWin('X'));

        // Test 2: Vertical win for O
        resetVals(); // Reset board
        board.placeTheMove('O', 2); // | |O| |
        board.placeTheMove('O', 5); // | |O| |
        board.placeTheMove('O', 8); // | |O| |
        assertTrue(board.checkWin('O'));

        // Test 3: Diagonal win for X (top-left to bottom-right)
        resetVals(); // Reset board
        board.placeTheMove('X', 1); // |X| | |
        board.placeTheMove('X', 5); // | |X| |
        board.placeTheMove('X', 9); // | | |X|
        assertTrue(board.checkWin('X'));

        // Test 4: Diagonal win for O (top-right to bottom-left)
        resetVals(); // Reset board
        board.placeTheMove('O', 3); // | | |O|
        board.placeTheMove('O', 5); // | |O| |
        board.placeTheMove('O', 7); // |O| | |
        assertTrue(board.checkWin('O'));

        // Test 5: No win yet
        resetVals(); // Reset board
        board.placeTheMove('X', 1);
        board.placeTheMove('O', 2);
        board.placeTheMove('X', 4);
        assertFalse(board.checkWin('X'));
        assertFalse(board.checkWin('O'));
    }

    /**
     * Tests the handleWinner method to ensure it correctly updates the number of wins for each player.
     */
    @Test
    public void handleWinnerTest() {
        resetVals();

        assertEquals(0, player1.getNumberOfWins()); // Player 1's wins should start at 0.
        assertEquals(0, player2.getNumberOfWins()); // Player 2's wins should start at 0.

        // Simulate Player 1 winning
        ticTacToe.handleWinnerTestMethod(player1);
        assertEquals(1, player1.getNumberOfWins()); // Player 1's wins should be 1 after one win.
        assertEquals(0, player2.getNumberOfWins()); // Player 2's wins should remain 0.

        // Simulate Player 2 winning
        ticTacToe.handleWinnerTestMethod(player2);
        assertEquals(1, player1.getNumberOfWins()); // Player 1's wins should remain 1.
        assertEquals(1, player2.getNumberOfWins()); // Player 2's wins should be 1 after one win.

        // Simulate Player 1 winning again
        ticTacToe.handleWinnerTestMethod(player1);
        assertEquals(2, player1.getNumberOfWins()); // Player 1's wins should be 2 after another win.
        assertEquals(1, player2.getNumberOfWins()); // Player 2's wins should remain 1.
    }

    /**
     * Tests the playAgain method to ensure it correctly handles user input for playing again.
     */
    @Test
    public void isValidPositionTest() {
        resetVals();

        // Test valid positions on 3x3 board
        assertTrue(board.isValidPosition("1"));
        assertTrue(board.isValidPosition("5"));
        assertTrue(board.isValidPosition("9"));

        // Test invalid positions (out of range)
        assertFalse(board.isValidPosition("0"));
        assertFalse(board.isValidPosition("10"));
        assertFalse(board.isValidPosition("-1"));

        // Test invalid positions (non-numeric)
        assertFalse(board.isValidPosition("a"));
        assertFalse(board.isValidPosition("!@#"));

        // Test invalid positions (already occupied)
        board.placeTheMove('X', 1); // Place 'X' at position 1
        assertFalse(board.isValidPosition("1")); // Position 1 should now be invalid
    }

    /**
     * Tests the playAgain method to ensure it correctly handles user input for playing again.
     */
    @Test
    public void isFullTest() {
        resetVals();

        // Test empty board
        assertFalse(board.isFull());

        // Fill the board completely
        for (int i = 1; i <= 9; i++) {
            board.placeTheMove('X', i);
        }
        assertTrue(board.isFull());

        // Reset the board and fill it partially
        resetVals();
        for (int i = 1; i <= 5; i++) {
            board.placeTheMove('X', i);
        }
        assertFalse(board.isFull());
    }

    /**
     * Tests the verifyBoardSize method to ensure it correctly validates board sizes.
     */
    @Test
    public void verifyBoardSizeTest() {
        resetVals();

        assertTrue(ticTacToe.verifyBoardSizeTestMethod("3")); // Valid size
        assertFalse(ticTacToe.verifyBoardSizeTestMethod("0")); // Invalid size (too small)
        assertTrue(ticTacToe.verifyBoardSizeTestMethod("10")); // Valid size (largest board)
        assertFalse(ticTacToe.verifyBoardSizeTestMethod("11")); // Invalid size (too large)
        assertFalse(ticTacToe.verifyBoardSizeTestMethod("a")); // Invalid size (non-numeric)
        assertFalse(ticTacToe.verifyBoardSizeTestMethod("!@#")); // Invalid size (non-numeric)
        assertTrue(ticTacToe.verifyBoardSizeTestMethod("5")); // Valid size

    }

}