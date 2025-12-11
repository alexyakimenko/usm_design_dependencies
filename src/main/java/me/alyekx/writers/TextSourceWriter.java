package me.alyekx.writers;

import me.alyekx.model.Player;

import java.nio.file.Path;
import java.util.List;

public class TextSourceWriter implements SourceWriter<Player> {
    private final Path output;

    public TextSourceWriter(Path output) {
        this.output = output;
    }

    @Override
    public void write(List<Player> data) {
        // Player[] -> .txt
    }
}
