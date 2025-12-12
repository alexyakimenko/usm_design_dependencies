package me.alyekx.orchestrator;

import me.alyekx.processing.Transformer;

import java.util.ArrayList;
import java.util.List;

public class TransformOrchestrator<T> {

    private final List<Transformer<T>> transformers = new ArrayList<>();

    public TransformOrchestrator(List<Transformer<T>> transformers) {
        this.transformers.addAll(transformers);
    }

    public void add(Transformer<T> transformer) {
        transformers.add(transformer);
    }

    public List<T> apply(List<T> input) {
        return input.stream().map(item -> {
            for (Transformer<T> transformer : transformers) {
                item = transformer.transform(item);
            }
            return item;
        }).toList();
    }
}
