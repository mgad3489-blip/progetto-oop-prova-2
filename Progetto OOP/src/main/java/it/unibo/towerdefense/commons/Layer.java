package it.unibo.towerdefense.commons;

import java.util.List;

/**
 * POJO for Tiled layer data.
 */
public class Layer {

    private String name;
    private String type;
    private List<Integer> data;

    // Default constructor for Jackson
    public Layer() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Integer> getData() {
        return data;
    }

    public void setData(List<Integer> data) {
        this.data = data;
    }
}