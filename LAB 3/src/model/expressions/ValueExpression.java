package model.expressions;

import model.adt.MyIDictionary;
import model.value.IValue;


public class ValueExpression implements IExpression {

    private IValue val;

    public ValueExpression(IValue val)
    {
        this.val = val;
    }

    @Override
    public IValue evaluate(MyIDictionary<String, IValue> symTbl) {
        return val;
    }

    @Override
    public String toString()
    {
        return val.toString();
    }


    public IExpression deepCopy() {
        return new ValueExpression(val);
    }
}
