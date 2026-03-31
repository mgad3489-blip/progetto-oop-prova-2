package it.unibo.towerdefense.model;

import java.util.List;
import java.util.ArrayList;
import it.unibo.towerdefense.commons.GameConstants;
import it.unibo.towerdefense.commons.MapLoader;
import it.unibo.towerdefense.commons.MapData;
import java.io.IOException;

/**
 * Main model class for the Tower Defense game.
 */
public class GameModel {

    private Map map;
    private Player player;
    private List<Wave> waves;
    private int currentWaveIndex;
    private GameState state;

    /**
     * Constructor for GameModel.
     */
    public GameModel() {
        this.player = new Player();
        this.waves = new ArrayList<>();
        this.currentWaveIndex = 0;
        this.state = GameState.PLAYING;
        generateWaves();
        loadMap();
    }

    /**
     * Loads the map from JSON file.
     */
    private void loadMap() {
        MapLoader loader = new MapLoader();
        MapData mapData = null;

        // Prefer source resources (for iterative editing) in this local setup.
        try {
            mapData = loader.loadMap("src/main/resources/maps/map.json");
            System.out.println("Loaded map from source: src/main/resources/maps/map.json");
        } catch (Exception e) {
            // continue to classpath fallback
        }

        if (mapData == null) {
            try {
                java.net.URL resource = getClass().getClassLoader().getResource("maps/map.json");
                if (resource != null) {
                    mapData = loader.loadMap(java.nio.file.Paths.get(resource.toURI()).toString());
                    System.out.println("Loaded map from classpath: " + resource);
                }
            } catch (Exception e) {
                // ignore and fallback
            }
        }

        if (mapData == null) {
            try {
                mapData = loader.loadMap("build/classes/maps/map.json");
                System.out.println("Loaded map from build/classes: build/classes/maps/map.json");
            } catch (Exception e) {
                // ignore and fallback
            }
        }

        if (mapData != null) {
            List<int[]> path = loader.extractPath(mapData);
            System.out.println("Map loaded - size " + mapData.getWidth() + "x" + mapData.getHeight() + ", path points=" + path.size());
            if (!path.isEmpty()) {
                int[] first = path.get(0);
                int[] last = path.get(path.size() - 1);
                System.out.println("Path first=" + first[0] + "," + first[1] + " last=" + last[0] + "," + last[1]);
            }
            this.map = new Map(path);
        } else {
            System.err.println("Could not load map from JSON, using default map.");
            this.map = new Map();
        }
    }

    /**
     * Generates waves.
     */
    private void generateWaves() {
        for (int i = 1; i <= 10; i++) { // 10 waves
            waves.add(new Wave(i));
        }
    }

    /**
     * Starts the next wave.
     */
    public void startNextWave() {
        if (currentWaveIndex < waves.size()) {
            Wave currentWave = waves.get(currentWaveIndex);
            // Place enemies at start
            for (Enemy enemy : currentWave.getEnemies()) {
                enemy.setPosition(0, map.getHeight() / 2);
            }
            currentWaveIndex++;
        }
    }

    /**
     * Updates the game state.
     */
    public void update() {
        if (state != GameState.PLAYING) {
            return;
        }

        // Move enemies
        for (Wave wave : waves) {
            for (Enemy enemy : wave.getEnemies()) {
                if (enemy.isAlive()) {
                    enemy.move();
                    // Check if reached end
                    if (enemy.getPositionX() >= map.getWidth()) {
                        player.takeBaseDamage(1); // Damage base
                        enemy.takeDamage(enemy.getHealth()); // Kill enemy
                    }
                }
            }
        }

        // Towers attack
        for (Tower tower : map.getTowers()) {
            for (Wave wave : waves) {
                for (Enemy enemy : wave.getEnemies()) {
                    if (enemy.isAlive() && tower.attack(enemy)) {
                        if (!enemy.isAlive()) {
                            player.addCoins(enemy.getReward());
                        }
                        break; // Tower attacks one enemy per turn
                    }
                }
            }
        }

        // Check win/lose
        if (!player.isBaseAlive()) {
            state = GameState.DEFEAT;
        } else if (currentWaveIndex >= waves.size() && waves.stream().allMatch(Wave::isCleared)) {
            state = GameState.VICTORY;
        }
    }

    /**
     * Builds a tower.
     * @param tower the tower
     * @param x x position
     * @param y y position
     * @return true if built
     */
    public boolean buildTower(Tower tower, int x, int y) {
        if (player.spendCoins(tower.getCost())) {
            return map.addTower(tower, x, y);
        }
        return false;
    }

    /**
     * Upgrades a tower.
     * @param tower the tower
     */
    public void upgradeTower(Tower tower) {
        int upgradeCost = tower.getCost() / 2; // Example
        if (player.spendCoins(upgradeCost)) {
            tower.upgrade();
        }
    }

    // Getters
    public Map getMap() {
        return map;
    }

    public Player getPlayer() {
        return player;
    }

    public GameState getState() {
        return state;
    }

    public int getCurrentWave() {
        return currentWaveIndex;
    }
}