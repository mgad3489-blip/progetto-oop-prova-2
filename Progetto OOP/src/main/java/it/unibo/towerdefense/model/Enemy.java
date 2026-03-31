package it.unibo.towerdefense.model;

import it.unibo.towerdefense.commons.GameConstants;

/**
 * Represents an enemy in the Tower Defense game.
 */
public class Enemy {

    private int health;
    private int speed;
    private int reward;
    private int positionX;
    private int positionY;
    private boolean alive;

    /**
     * Constructor for Enemy with custom values.
     * @param health initial health
     * @param speed movement speed
     * @param reward coins given when killed
     */
    public Enemy(int health, int speed, int reward) {
        this.health = health;
        this.speed = speed;
        this.reward = reward;
        this.positionX = 0;
        this.positionY = 0;
        this.alive = true;
    }

    /**
     * Takes damage from a tower.
     * @param damage amount of damage
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health <= 0) {
            this.alive = false;
        }
    }

    /**
     * Moves the enemy along the path.
     */
    public void move() {
        // Simple movement logic, to be implemented based on map
        this.positionX += speed;
    }

    // Getters and setters
    public int getHealth() {
        return health;
    }

    public int getSpeed() {
        return speed;
    }

    public int getReward() {
        return reward;
    }

    public int getPositionX() {
        return positionX;
    }

    public int getPositionY() {
        return positionY;
    }

    public boolean isAlive() {
        return alive;
    }

    public void setPosition(int x, int y) {
        this.positionX = x;
        this.positionY = y;
    }
}