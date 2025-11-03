package model.value;

import model.type.IType;
import model.type.StrType;

public class StrValue implements IValue{
    private String value;

    public StrValue(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public IType getType() {
        return new StrType();
    }

    @Override
    public boolean equals(IValue value) {
        return value instanceof StrValue && ((StrValue) value).value.equals(this.value);
    }

    public String toString(){
        return value;
    }
}