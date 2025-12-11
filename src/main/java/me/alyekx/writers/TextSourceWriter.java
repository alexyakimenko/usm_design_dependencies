package me.alyekx.writers;

import me.alyekx.model.Player;

import java.io.IOException;
import java.nio.file.Files;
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
        try {
            List<String> lines = data.stream()
                    .map(player -> "%d:%s:%.2f".formatted(player.getId(), player.getName(), player.getHealth()))
                    .toList();
            Files.write(output, lines);
        } catch (IOException e) {
            throw new RuntimeException("Failed to write text to file: " + output, e);
        }
    }
}
