package model.statements;

import exceptions.ExpressionException;
import exceptions.StatementException;
import model.expressions.IExpression;
import model.state.PrgState;
import model.type.BoolType;
import model.value.BoolValue;
import model.value.IValue;

public class IfStatement implements IStatement {

    IExpression condition;
    private IStatement thenStatement;
    private IStatement elseStatement;

    public IfStatement(IExpression condition, IStatement thenStatement, IStatement elseStatement)
    {
        this.condition = condition;
        this.thenStatement = thenStatement;
        this.elseStatement = elseStatement;
    }

    public PrgState execute(PrgState state) throws StatementException, ExpressionException
    {
        IValue val = this.condition.evaluate(state.getSymTable());
        if(! val.getType().equals(new BoolType()))
        {
            throw new StatementException("The condition is not boolean!\n");
        }
        if(((BoolValue)val).getValue())
        {
            state.getExecStack().push(thenStatement);
        }
        else {
            state.getExecStack().push(elseStatement);
        }
        return state;
    }

    public IStatement deepCopy() {
        return new IfStatement(condition.deepCopy(), thenStatement.deepCopy(), elseStatement.deepCopy());
    }

    @Override
    public String toString() {
        return "IF(" + condition.toString() + ") THEN { " + thenStatement.toString() + "} ELSE {" + elseStatement.toString() + "}";
    }
}
