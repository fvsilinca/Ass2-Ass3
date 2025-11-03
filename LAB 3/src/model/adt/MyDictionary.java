package model.adt;

import exceptions.ExpressionException;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MyDictionary<K, V> implements MyIDictionary<K, V> {

    Map<K, V> map;

    public MyDictionary()
    {
        map = new HashMap<K, V>();
    }

    @Override
    public void put(K key, V value) {

    }

    @Override
    public void insert(K key, V val) {
        this.map.put(key, val);
    }

    @Override
    public void remove(K key) throws ExpressionException {

        if(this.map.containsKey(key))
        {
            this.map.remove(key);
        }
        else
            throw new ExpressionException("Key not found!\n");


    }

    @Override
    public boolean contains(K key) {
        return this.map.containsKey(key);
    }

    @Override
    public V get(K key) throws ExpressionException {
        if( this.map.containsKey(key) )
            return this.map.get(key);
        else
            throw new ExpressionException("Key not found");

    }

    @Override
    public String toString()
    {
        return map.toString();

    }

}
