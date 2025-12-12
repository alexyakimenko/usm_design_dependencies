package me.alyekx.services;

import me.alyekx.processing.Sorter;
import me.alyekx.processing.Transformer;
import me.alyekx.readers.SourceReader;
import me.alyekx.writers.SourceWriter;

import java.util.ArrayList;
import java.util.List;

public class PipelineService<T> {
    private final SourceReader<T> reader;
    private final SourceWriter<T> writer;

    private final List<Transformer<T>> transformers = new ArrayList<>();
    private Sorter<T> sorter;

    public PipelineService(SourceReader<T> reader, SourceWriter<T> writer) {
        this.reader = reader;
        this.writer = writer;
    }

    public PipelineService<T> addTransformer(Transformer<T> transformer) {
        transformers.add(transformer);
        return this;
    }

    public PipelineService<T> withSorter(Sorter<T> sorter) {
        this.sorter = sorter;
        return this;
    }

    public void execute() {
        List<T> data = reader.read();

        List<T> result = data.stream().map(item -> {
            for (Transformer<T> transformer : transformers) {
                return transformer.transform(item);
            }
            return item;
        }).toList();

        if (sorter != null) {
            result = sorter.sort(result);
        }

        writer.write(result);
    }
}
