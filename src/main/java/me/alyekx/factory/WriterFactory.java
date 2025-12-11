package me.alyekx.factory;

import me.alyekx.format.OutputFormat;
import me.alyekx.model.Player;
import me.alyekx.writers.SourceWriter;

public interface WriterFactory {
    SourceWriter<Player> create(OutputFormat format);
}
