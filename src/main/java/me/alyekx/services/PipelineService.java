package me.alyekx.services;

import me.alyekx.orchestrator.BatchOrchestrator;
import me.alyekx.orchestrator.TransformOrchestrator;
import me.alyekx.processing.BatchProcessor;
import me.alyekx.processing.Sorter;
import me.alyekx.processing.Transformer;
import me.alyekx.readers.SourceReader;
import me.alyekx.writers.SourceWriter;

import java.util.List;

public class PipelineService<T> {
    private final SourceReader<T> reader;
    private final SourceWriter<T> writer;

    private final TransformOrchestrator<T> transformOrchestrator = new TransformOrchestrator<>(List.of());
    private final BatchOrchestrator<T> batchOrchestrator = new BatchOrchestrator<>(List.of());

    private Sorter<T> sorter;

    public PipelineService(SourceReader<T> reader, SourceWriter<T> writer) {
        this.reader = reader;
        this.writer = writer;
    }

    public PipelineService<T> addTransformer(Transformer<T> transformer) {
        transformOrchestrator.add(transformer);
        return this;
    }

    public PipelineService<T> addBatchProcessor(BatchProcessor<T> processor) {
        batchOrchestrator.add(processor);
        return this;
    }

    public PipelineService<T> withSorter(Sorter<T> sorter) {
        this.sorter = sorter;
        return this;
    }

    public void execute() {
        List<T> data = reader.read();

        data = transformOrchestrator.apply(data);

        data = batchOrchestrator.apply(data);

        if (sorter != null) {
            data = sorter.sort(data);
        }

        writer.write(data);
    }
}
