package me.alyekx.orchestrator;

import me.alyekx.processing.BatchProcessor;

import java.util.ArrayList;
import java.util.List;

public class BatchOrchestrator<T> {

    private final List<BatchProcessor<T>> steps = new ArrayList<>();

    public BatchOrchestrator(List<BatchProcessor<T>> processors) {
        this.steps.addAll(processors);
    }

    public void add(BatchProcessor<T> processor) {
        steps.add(processor);
    }

    public List<T> apply(List<T> input) {
        List<T> current = input;

        for (BatchProcessor<T> step : steps) {
            current = step.process(current);
        }

        return current;
    }
}

