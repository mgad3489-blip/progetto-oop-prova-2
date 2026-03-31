package it.unibo.towerdefense.model;

import java.util.List;
import java.util.ArrayList;
import it.unibo.towerdefense.commons.GameConstants;

/**
 * Represents the game map with path and tower positions.
 */
public class Map {

    private int width;
    private int height;
    private List<int[]> path; // List of [x,y] coordinates for the path
    private List<Tower> towers;

    /**
     * Constructor for Map with custom path.
     * @param path the path coordinates
     */
    public Map(List<int[]> path) {
        this.width = GameConstants.MAP_WIDTH;
        this.height = GameConstants.MAP_HEIGHT;
        this.path = path;
        this.towers = new ArrayList<>();
    }

    /**
     * Constructor for Map with default path (for backward compatibility).
     */
    public Map() {
        this.width = GameConstants.MAP_WIDTH;
        this.height = GameConstants.MAP_HEIGHT;
        this.path = new ArrayList<>();
        this.towers = new ArrayList<>();
        // Default path: simple straight line
        for (int x = 0; x < width; x++) {
            path.add(new int[]{x, height / 2});
        }
    }

    /**
     * Checks if a position is on the path.
     * @param x x coordinate
     * @param y y coordinate
     * @return true if on path
     */
    public boolean isOnPath(int x, int y) {
        for (int[] point : path) {
            if (point[0] == x && point[1] == y) {
                return true;
            }
        }
        return false;
    }

    /**
     * Adds a tower at position if valid.
     * @param tower the tower
     * @param x x position
     * @param y y position
     * @return true if added
     */
    public boolean addTower(Tower tower, int x, int y) {
        if (!isOnPath(x, y) && x >= 0 && x < width && y >= 0 && y < height) {
            tower.setPosition(x, y);
            towers.add(tower);
            return true;
        }
        return false;
    }

    /**
     * Gets the next position on path.
     * @param currentX current x
     * @param currentY current y
     * @return next [x,y] or null
     */
    public int[] getNextPathPosition(int currentX, int currentY) {
        for (int i = 0; i < path.size() - 1; i++) {
            if (path.get(i)[0] == currentX && path.get(i)[1] == currentY) {
                return path.get(i + 1);
            }
        }
        return null; // End of path
    }

    // Getters
    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public List<Tower> getTowers() {
        return towers;
    }

    public List<int[]> getPath() {
        return path;
    }
}