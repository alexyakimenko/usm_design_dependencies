package me.alyekx.writers;

import java.util.List;

public interface SourceWriter<T> {
    void write(List<T> data);
}
