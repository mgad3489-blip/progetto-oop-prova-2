package it.unibo.towerdefense.controller;

import it.unibo.towerdefense.model.GameModel;
import it.unibo.towerdefense.model.Tower;
import it.unibo.towerdefense.view.GameView;

/**
 * Controller for the Tower Defense game.
 */
public class GameController {

    private GameModel model;
    private GameView view;

    /**
     * Constructor for GameController.
     * @param model the game model
     * @param view the game view
     */
    public GameController(GameModel model, GameView view) {
        this.model = model;
        this.view = view;
    }

    /**
     * Starts the game.
     */
    public void startGame() {
        view.displayWelcome();
        gameLoop();
    }

    /**
     * Main game loop.
     */
    private void gameLoop() {
        while (model.getState() == it.unibo.towerdefense.model.GameState.PLAYING) {
            view.displayGameState(model);
            handleInput();
            model.update();
            try {
                Thread.sleep(1000); // Simple delay
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        view.displayEndGame(model.getState());
    }

    /**
     * Handles user input.
     */
    private void handleInput() {
        // For now, simple auto actions
        // In a real game, get input from view
        if (model.getCurrentWave() == 0) {
            model.startNextWave();
        }
        // Auto build a tower if possible
        Tower tower = new Tower();
        model.buildTower(tower, 5, 2);
    }
}