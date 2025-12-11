package me.alyekx.factory;

import me.alyekx.model.Player;
import me.alyekx.readers.SourceReader;

import java.nio.file.Path;

public interface ReaderFactory {
    SourceReader<Player> fromFile(Path path);
    SourceReader<Player> random(int count);
}