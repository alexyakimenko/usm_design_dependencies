package me.alyekx.factory;

import me.alyekx.format.JsonFormat;
import me.alyekx.format.OutputFormat;
import me.alyekx.format.TextFormat;
import me.alyekx.model.Player;
import me.alyekx.writers.JsonSourceWriter;
import me.alyekx.writers.SourceWriter;
import me.alyekx.writers.TextSourceWriter;

import java.nio.file.Path;

public class WriterFactoryImpl implements WriterFactory {
    @Override
    public SourceWriter<Player> create(OutputFormat format) {
        return switch (format) {
            case JsonFormat ignored -> new JsonSourceWriter(Path.of("out.json"));
            case TextFormat ignored -> new TextSourceWriter(Path.of("out.txt"));
        };
    }
}
