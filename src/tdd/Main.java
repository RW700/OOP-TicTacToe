package tdd;

import java.util.Scanner;

/**
 * Entry point for the TicTacToe application.
 */
public class Main {
    /**
     * Main method to start the TicTacToe game.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        System.out.println("How many players [0-2]?");

        Scanner sc = new Scanner(System.in);
        String userDecision = sc.nextLine();

        while (!userDecision.equals("0") && !userDecision.equals("1") && !userDecision.equals("2")) {
            System.out.println("Invalid input. Please enter 0, 1, or 2.");
            userDecision = sc.nextLine();
        }

        TicTacToe game;

        if (userDecision.equals("0")) {
            // auto player vs. auto player
            Player player1 = new AutoPlayer("AUTO-PLAYER-X", 1, 'X');
            Player player2 = new AutoPlayer("AUTO-PLAYER-O", 2, 'O');
            game = new TicTacToe(player1, player2);
        } else if (userDecision.equals("1")) {
            // 1 player vs. auto player
            Player player1 = new Player("PLAYER-X", 1, 'X');
            Player player2 = new AutoPlayer("AUTO-PLAYER-O", 2, 'O');
            game = new TicTacToe(player1, player2);
        } else {
            game = new TicTacToe();
        }

        game.play();
    }
}
