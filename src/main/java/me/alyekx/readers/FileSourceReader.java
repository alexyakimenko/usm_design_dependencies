package me.alyekx.readers;

import me.alyekx.model.Player;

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
        return null;
    }

}
