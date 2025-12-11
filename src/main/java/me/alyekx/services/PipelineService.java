package me.alyekx.services;

import me.alyekx.readers.SourceReader;
import me.alyekx.writers.SourceWriter;

import java.util.List;

public class PipelineService<T> {
    private final SourceReader<T> reader;
    private final SourceWriter<T> writer;

    public PipelineService(SourceReader<T> reader, SourceWriter<T> writer) {
        this.reader = reader;
        this.writer = writer;
    }

    public void execute() {
        List<T> data = reader.read();
        writer.write(data);
    }
}
