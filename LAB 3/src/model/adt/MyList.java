package model.adt;

import java.util.ArrayList;
import java.util.List;


public class MyList<T> implements  MyIList<T> {

    List<T> list;

    public MyList()
    {
        list = new ArrayList<>();
    }


    @Override
    public void add(T elem) {
        list.add(elem);
    }

    @Override
    public List<T> getAll() {
        return list;
    }

    @Override
    public String toString() {
        return list.toString();
    }

    @Override
    public void remove(T element) {
        list.remove(element);
    }



}
