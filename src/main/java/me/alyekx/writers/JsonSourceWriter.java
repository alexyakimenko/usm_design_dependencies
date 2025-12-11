package me.alyekx.writers;

import me.alyekx.model.Player;

import java.nio.file.Path;
import java.util.List;

public class JsonSourceWriter implements SourceWriter<Player> {
    private final Path output;

    public JsonSourceWriter(Path output) {
        this.output = output;
    }

    @Override
    public void write(List<Player> data) {
        // Player[] -> json
    }
}
