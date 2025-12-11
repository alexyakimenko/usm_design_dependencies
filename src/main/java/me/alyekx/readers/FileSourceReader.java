package me.alyekx.readers;

import me.alyekx.model.Player;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileSourceReader implements SourceReader<Player> {
    private final Path path;

    public FileSourceReader(Path path) {
        this.path = path;
    }

    @Override
    public List<Player> read() {
        // file -> Player[]
        try (var stream = Files.lines(path)) {
            return stream.map(this::parseLine).toList();
        } catch (IOException e) {
            throw new RuntimeException("Failed to read file: " + path, e);
        }
    }

    private Player parseLine(String line) {
        String[] parts = line.split(":");

        int id = Integer.parseInt(parts[0].trim());
        String name = parts[1].trim();
        double health = Double.parseDouble(parts[2].trim());

        return new Player(id, name, health);
    }
}
