package it.unibo.towerdefense.commons;

import java.util.List;

/**
 * POJO for Tiled JSON map data.
 */
public class MapData {

    private int width;
    private int height;
    private List<Layer> layers;

    // Default constructor for Jackson
    public MapData() {}

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public List<Layer> getLayers() {
        return layers;
    }

    public void setLayers(List<Layer> layers) {
        this.layers = layers;
    }
}