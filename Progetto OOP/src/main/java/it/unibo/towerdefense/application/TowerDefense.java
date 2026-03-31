package it.unibo.towerdefense.application;

import it.unibo.towerdefense.controller.GameController;
import it.unibo.towerdefense.model.GameModel;
import it.unibo.towerdefense.view.GameView;

/**
 * Main class for the Tower Defense game.
 */
public class TowerDefense {

    /**
     * Main method to start the game.
     * @param args command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Tower Defense Game Starting...");
        GameModel model = new GameModel();
        GameView view = new GameView();
        GameController controller = new GameController(model, view);
        controller.startGame();
    }
}