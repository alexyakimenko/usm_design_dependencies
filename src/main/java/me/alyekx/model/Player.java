package me.alyekx.model;

public class Player {
    private final int id;
    private final String name;
    private double health;

    public Player(int id, String name, double health) {
        this.id = id;
        this.name = name;
        this.health = health;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getHealth() { return health; }

    public void setHealth(double health) { this.health = health; }

    @Override
    public String toString() {
        return "Player{id=%d, name='%s', value=%.2f}".formatted(id, name, health);
    }
}

