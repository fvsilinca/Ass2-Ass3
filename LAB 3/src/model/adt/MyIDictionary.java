package model.adt;

import exceptions.ExpressionException;

import java.util.Set;

public interface MyIDictionary<K, V> {

    void insert(K key, V val);

    void remove(K key ) throws ExpressionException;

    boolean contains(K key);

    void put(K key, V value);

    V get(K key)throws ExpressionException;
    String toString();














}
