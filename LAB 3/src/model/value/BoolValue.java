package model.value;
import model.type.BoolType;
import model.type.IType;


public class BoolValue implements IValue{

    private boolean val;

    public BoolValue(boolean val)
    {
        this.val = val;
    }

    public boolean getValue()
    {
        return val;
    }

    @Override
    public IType getType() {
        return new BoolType();
    }

    @Override
    public boolean equals(IValue other) {
        return other.getType() instanceof BoolType && ((BoolValue)other).getValue() == this.getValue();
    }

    public String toString()
    {
        return Boolean.toString(this.val);
    }
}
