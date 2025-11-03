package model.adt;

import exceptions.EmptyStackException;

import java.util.Stack;

public class MyStack<T> implements MyIStack<T> {

    Stack<T> stack;

    public MyStack() {
        stack = new Stack<>();
    }

    @Override
    public T pop() throws EmptyStackException {
        if(stack.isEmpty())
            throw new EmptyStackException("The stack is empty!");
        else
            return this.stack.pop();
    }

    @Override
    public void push(T elem) {

        this.stack.push(elem);

    }

    @Override
    public boolean isEmpty() {
        return this.stack.isEmpty();
    }

    @Override
    public int size() {
        return this.stack.size();
    }

    @Override
    public String toString()
    {
        return stack.toString();
    }
}
