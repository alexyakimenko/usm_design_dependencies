package me.alyekx.factory;

import me.alyekx.model.Player;
import me.alyekx.readers.FileSourceReader;
import me.alyekx.readers.RandomSourceReader;
import me.alyekx.readers.SourceReader;

import java.nio.file.Path;

public class ReaderFactoryImpl implements ReaderFactory {

    @Override
    public SourceReader<Player> fromFile(Path path) {
        return new FileSourceReader(path);
    }

    @Override
    public SourceReader<Player> random(int count) {
        return new RandomSourceReader(count);
    }
}