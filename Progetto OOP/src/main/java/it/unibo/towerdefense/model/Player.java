package it.unibo.towerdefense.model;

import it.unibo.towerdefense.commons.GameConstants;

/**
 * Represents the player with resources and base health.
 */
public class Player {

    private int coins;
    private int baseHealth;

    /**
     * Constructor for Player.
     */
    public Player() {
        this.coins = GameConstants.STARTING_COINS;
        this.baseHealth = GameConstants.BASE_HEALTH;
    }

    /**
     * Adds coins.
     * @param amount amount to add
     */
    public void addCoins(int amount) {
        this.coins += amount;
    }

    /**
     * Spends coins if possible.
     * @param amount amount to spend
     * @return true if spent
     */
    public boolean spendCoins(int amount) {
        if (this.coins >= amount) {
            this.coins -= amount;
            return true;
        }
        return false;
    }

    /**
     * Takes damage to base.
     * @param damage amount
     */
    public void takeBaseDamage(int damage) {
        this.baseHealth -= damage;
    }

    // Getters
    public int getCoins() {
        return coins;
    }

    public int getBaseHealth() {
        return baseHealth;
    }

    public boolean isBaseAlive() {
        return baseHealth > 0;
    }
}