package model.state;

import model.adt.MyIDictionary;
import model.adt.MyIList;
import model.adt.MyIStack;
import model.statements.IStatement;
import model.value.IValue;
import model.value.StrValue;

import java.io.BufferedReader;


public class PrgState {

    private MyIStack<IStatement> execStack;
    private MyIDictionary<String, IValue> symTable;
    private MyIList<String> outputList;
    private IStatement originalStatement;
    private MyIDictionary<StrValue, BufferedReader> fileTable;

    public PrgState(IStatement initState, MyIStack<IStatement> execStack, MyIDictionary<String, IValue> symTable,  MyIList<String> outputList, MyIDictionary<StrValue, BufferedReader> fileTable)
    {
        this.execStack = execStack;
        this.symTable = symTable;
        this.outputList = outputList;
        this.originalStatement = initState.deepCopy();
        this.fileTable = fileTable;

        this.execStack.push(initState);
    }

    public MyIDictionary<String, IValue> getSymTable()
    {
        return symTable;
    }

    public MyIDictionary<StrValue, BufferedReader> getFileTable() {
        return fileTable;
    }

    public MyIStack<IStatement> getExecStack()
    {
        return execStack;
    }

    public MyIList<String> getOutputList()
    {
        return outputList;
    }

    @Override
    public String toString()
    {
        return execStack.toString() + "\n" + symTable.toString() + "\n" + outputList.toString() + "\n" + this.toStringFile() + "\n";
    }


    public String toStringFile(){
        String s = "File Table:\n";
        for (StrValue str : fileTable.getKeys()){
            s += str.getValue() + "\n";
        }
        return s;
    }


}
