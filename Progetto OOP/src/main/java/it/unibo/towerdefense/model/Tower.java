package it.unibo.towerdefense.model;

import it.unibo.towerdefense.commons.GameConstants;

/**
 * Represents a tower in the Tower Defense game.
 */
public class Tower {

    private int damage;
    private int range;
    private int cost;
    private int level;
    private int positionX;
    private int positionY;
    private int health;

    /**
     * Constructor for Tower.
     */
    public Tower() {
        this.damage = GameConstants.TOWER_DAMAGE;
        this.range = GameConstants.TOWER_RANGE;
        this.cost = GameConstants.TOWER_COST;
        this.level = 1;
        this.health = GameConstants.TOWER_HEALTH;
    }

    /**
     * Attacks an enemy if in range.
     * @param enemy the enemy to attack
     * @return true if attack was successful
     */
    public boolean attack(Enemy enemy) {
        double distance = Math.sqrt(Math.pow(enemy.getPositionX() - positionX, 2) + Math.pow(enemy.getPositionY() - positionY, 2));
        if (distance <= range) {
            enemy.takeDamage(damage);
            return true;
        }
        return false;
    }

    /**
     * Upgrades the tower.
     */
    public void upgrade() {
        this.level++;
        this.damage += 5; // Example upgrade
        this.range += 1;
    }

    /**
     * Takes damage.
     * @param damage amount
     */
    public void takeDamage(int damage) {
        this.health -= damage;
    }

    // Getters and setters
    public int getDamage() {
        return damage;
    }

    public int getRange() {
        return range;
    }

    public int getCost() {
        return cost;
    }

    public int getLevel() {
        return level;
    }

    public int getPositionX() {
        return positionX;
    }

    public int getPositionY() {
        return positionY;
    }

    public void setPosition(int x, int y) {
        this.positionX = x;
        this.positionY = y;
    }

    public int getHealth() {
        return health;
    }

    public boolean isAlive() {
        return health > 0;
    }
}