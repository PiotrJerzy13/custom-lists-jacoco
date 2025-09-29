package com.piotrwojnarowski;
import java.util.Collection;
import java.lang.Iterable;

public interface List<T> extends Iterable<T> {

    void add(T t);

    void add(int index, T t);

    void addAll(Collection<? extends T> collection);

    T get(int index);

    T remove(int index);
}
