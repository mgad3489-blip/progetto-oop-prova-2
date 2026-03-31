package it.unibo.towerdefense.view;

import it.unibo.towerdefense.model.GameModel;
import it.unibo.towerdefense.model.GameState;

/**
 * View for the Tower Defense game (console-based).
 */
public class GameView {

    /**
     * Displays welcome message.
     */
    public void displayWelcome() {
        System.out.println("Welcome to Tower Defense!");
    }

    /**
     * Displays the current game state.
     * @param model the game model
     */
    public void displayGameState(GameModel model) {
        System.out.println("Wave: " + model.getCurrentWave());
        System.out.println("Coins: " + model.getPlayer().getCoins());
        System.out.println("Base Health: " + model.getPlayer().getBaseHealth());
        System.out.println("Towers: " + model.getMap().getTowers().size());
        // Simple map representation
        for (int y = 0; y < model.getMap().getHeight(); y++) {
            for (int x = 0; x < model.getMap().getWidth(); x++) {
                final int fx = x;
                final int fy = y;
                boolean hasTower = model.getMap().getTowers().stream().anyMatch(t -> t.getPositionX() == fx && t.getPositionY() == fy);
                boolean onPath = model.getMap().isOnPath(x, y);
                if (hasTower) {
                    System.out.print("T ");
                } else if (onPath) {
                    System.out.print(". ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    /**
     * Displays end game message.
     * @param state the game state
     */
    public void displayEndGame(GameState state) {
        if (state == GameState.VICTORY) {
            System.out.println("Victory! You won the game.");
        } else {
            System.out.println("Defeat! Game over.");
        }
    }
}