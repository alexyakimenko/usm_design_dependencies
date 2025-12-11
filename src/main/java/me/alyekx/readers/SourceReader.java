package me.alyekx.readers;

import java.util.List;

public interface SourceReader<T> {
    List<T> read();
}

