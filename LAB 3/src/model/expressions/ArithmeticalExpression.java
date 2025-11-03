package model.expressions;
import exceptions.ExpressionException;
import model.adt.MyIDictionary;
import model.type.IntType;
import model.value.IValue;
import model.value.IntValue;

public class ArithmeticalExpression implements IExpression{

    private IExpression left;
    private IExpression right;
    private ArithmeticalOperation operation;

    public ArithmeticalExpression( IExpression left, IExpression right, ArithmeticalOperation operation )
    {
        this.left = left;
        this.right = right;
        this.operation = operation;
    }


    @Override
    public IValue evaluate(MyIDictionary<String, IValue> symTbl) throws ExpressionException {

        IValue leftIVal = left.evaluate(symTbl);
        IValue rightIVal = right.evaluate(symTbl);

        if (leftIVal == null || rightIVal == null){
            throw new ExpressionException("Left and Right expressions cannot be null");
        }

        if(!(leftIVal.getType().equals(new IntType()) || rightIVal.getType().equals(new IntType() )))
        {
            throw new ExpressionException("These values are not integers!");
        }

        int leftVal = ((IntValue) leftIVal).getValue();
        int rightVal = ((IntValue) rightIVal).getValue();

        switch(operation) {
            case PLUS -> {
                return new IntValue(leftVal + rightVal);
            }
            case MINUS -> {
                return new IntValue(leftVal - rightVal);
            }
            case MULTIPLY -> {
                return new IntValue(leftVal * rightVal);
            }
            case DIVIDE -> {
                if (leftVal == 0)
                    throw new ExpressionException("Division by zero!");

                return new IntValue(leftVal / rightVal);
            }

            default -> {
                throw new ExpressionException("Invalid operation!");
            }
        }
    }

    public String enumerationToString()
    {
        switch( operation )
        {
            case PLUS -> { return "+"; }
            case MINUS -> { return "-"; }
            case MULTIPLY -> { return "*"; }
            case DIVIDE -> { return "/"; }

            default -> { return ""; }
        }
    }

    @Override
    public String toString()
    {
        return left.toString() + enumerationToString() + right.toString();
    }


    public IExpression deepCopy() {
        return new ArithmeticalExpression(left.deepCopy(), right.deepCopy(), operation);
    }


}
