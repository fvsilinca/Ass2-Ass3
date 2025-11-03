package model.statements;

import exceptions.ExpressionException;
import exceptions.StatementException;
import model.state.PrgState;

public class CompStatement implements IStatement {

    private IStatement first;
    private IStatement second;

    public CompStatement(IStatement first, IStatement second)
    {
        this.first = first;
        this.second = second;
    }

    @Override
    public String toString() {
        return "(" + first.toString() + "; " + second.toString() + ")";
    }

    @Override
    public PrgState execute(PrgState state) throws StatementException, ExpressionException {
        state.getExecStack().push(this.second);
        state.getExecStack().push(this.first);
        return state;
    }


    public IStatement deepCopy() {
        return new CompStatement(first.deepCopy(), second.deepCopy());
    }




}
