package it.unibo.towerdefense.model;

import java.util.List;
import java.util.ArrayList;
import it.unibo.towerdefense.commons.GameConstants;

/**
 * Represents a wave of enemies.
 */
public class Wave {

    private List<Enemy> enemies;
    private int waveNumber;

    /**
     * Constructor for Wave.
     * @param waveNumber the wave number
     */
    public Wave(int waveNumber) {
        this.waveNumber = waveNumber;
        this.enemies = new ArrayList<>();
        generateEnemies();
    }

    /**
     * Generates enemies for this wave.
     */
    private void generateEnemies() {
        int numEnemies = 5 + waveNumber * 2; // Increasing number
        for (int i = 0; i < numEnemies; i++) {
            int health = GameConstants.ENEMY_HEALTH + waveNumber * 5;
            int speed = GameConstants.ENEMY_SPEED;
            int reward = GameConstants.ENEMY_REWARD;
            enemies.add(new Enemy(health, speed, reward));
        }
    }

    /**
     * Gets the list of enemies.
     * @return list of enemies
     */
    public List<Enemy> getEnemies() {
        return enemies;
    }

    /**
     * Checks if the wave is cleared (all enemies dead).
     * @return true if cleared
     */
    public boolean isCleared() {
        return enemies.stream().allMatch(e -> !e.isAlive());
    }

    public int getWaveNumber() {
        return waveNumber;
    }
}