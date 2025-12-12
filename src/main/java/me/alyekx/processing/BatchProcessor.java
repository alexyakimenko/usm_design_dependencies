package me.alyekx.processing;

import java.util.List;

public interface BatchProcessor<T> {
    List<T> process(List<T> input);
}
