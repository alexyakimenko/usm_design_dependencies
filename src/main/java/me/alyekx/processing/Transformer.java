package me.alyekx.processing;

public interface Transformer<T> {
    T transform(T value);
}
