package it.unibo.towerdefense.commons;

/**
 * Constants for the Tower Defense game.
 */
public final class GameConstants {

    // Map dimensions
    public static final int MAP_WIDTH = 20;
    public static final int MAP_HEIGHT = 10;

    // Tower defaults
    public static final int TOWER_DAMAGE = 10;
    public static final int TOWER_RANGE = 5;
    public static final int TOWER_COST = 50;
    public static final int TOWER_HEALTH = 20;

    // Enemy defaults
    public static final int ENEMY_HEALTH = 10;
    public static final int ENEMY_SPEED = 1;
    public static final int ENEMY_REWARD = 10;

    // Player defaults
    public static final int STARTING_COINS = 100;
    public static final int BASE_HEALTH = 100;

    private GameConstants() {
        // Utility class
    }
}