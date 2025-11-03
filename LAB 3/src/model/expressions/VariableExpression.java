package model.expressions;

import exceptions.ExpressionException;
import model.adt.MyIDictionary;
import model.value.IValue;


public class VariableExpression implements IExpression {

    private String var;

    public VariableExpression(String var)
    {
        this.var = var;
    }

    @Override
    public IValue evaluate(MyIDictionary<String, IValue> symTbl) throws ExpressionException {
        return symTbl.get(this.var);
    }

    @Override
    public String toString()
    {
        return var;
    }

    public IExpression deepCopy() {
        return new VariableExpression(var);
    }

}
