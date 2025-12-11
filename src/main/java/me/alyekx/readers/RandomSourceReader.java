package me.alyekx.readers;

import me.alyekx.model.Player;

import java.util.List;

public class RandomSourceReader implements SourceReader<Player> {
    private final int count;

    public RandomSourceReader(int count) {
        this.count = count;
    }

    @Override
    public List<Player> read() {
        // random -> Player[]
        return null;
    }
}