package model.value;
import model.type.IType;
import model.type.IntType;

public class IntValue implements IValue{

    private int number;

    public IntValue( int number ) {
        this.number = number;
    }

    public int getValue()
    {
        return this.number;
    }

   public IType getType() {
        return new IntType();
    }

    @Override
    public boolean equals(IValue val) {
        return val.getType() instanceof IntType && ((IntValue)val).getValue() == this.getValue();
    }

    @Override
    public String toString() {
        return Integer.toString(this.number);
    }
}
