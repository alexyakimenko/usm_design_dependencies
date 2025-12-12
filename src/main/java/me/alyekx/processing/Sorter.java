package me.alyekx.processing;

import java.util.List;

public interface Sorter<T> {
    List<T> sort(List<T> data);
}