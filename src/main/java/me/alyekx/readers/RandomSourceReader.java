package me.alyekx.readers;

import me.alyekx.model.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomSourceReader implements SourceReader<Player> {
    private final int count;
    private final Random random = new Random();

    public RandomSourceReader(int count) {
        this.count = count;
    }

    @Override
    public List<Player> read() {
        // random -> Player[]
        List<Player> list = new ArrayList<>(count);

        for (int i = 0; i < count; i++) {
            int id = i + 1;
            String name = "Player-" + (i + 1);
            double value = random.nextInt() % 100;

            list.add(new Player(id, name, value));
        }

        return list;
    }
}