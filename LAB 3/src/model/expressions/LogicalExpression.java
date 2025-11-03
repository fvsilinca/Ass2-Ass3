package model.expressions;

import exceptions.ExpressionException;
import model.adt.MyIDictionary;
import model.type.BoolType;
import model.value.BoolValue;
import model.value.IValue;

public class LogicalExpression implements IExpression {

    private IExpression left;
    private IExpression right;
    private LogicalOperation operation;

    public LogicalExpression(IExpression left, IExpression right, LogicalOperation operation)
    {
        this.left = left;
        this.operation = operation;
        this.right = right;
    }

    @Override
    public String toString()
    {
        return " " + left.toString() + " " + operation.toString() + " " + right.toString();
    }

    @Override
    public IValue evaluate(MyIDictionary<String, IValue> symTbl) throws ExpressionException {

        IValue left = this.left.evaluate(symTbl);
        IValue right = this.right.evaluate(symTbl);

        if(!(left.getType().equals(new BoolType()) && right.getType().equals(new BoolType())))
            throw new ExpressionException("The values are not all boolean!");

        Boolean leftVal = ((BoolValue)(left)).getValue();
        Boolean rightVal = ((BoolValue)(right)).getValue();

        if( this.operation == LogicalOperation.AND )
            return new BoolValue( rightVal && leftVal );
        else
            return new BoolValue( leftVal || rightVal );
    }

    public IExpression deepCopy() {
        return new LogicalExpression(this.left.deepCopy(),  this.right.deepCopy(), this.operation);
    }

}
