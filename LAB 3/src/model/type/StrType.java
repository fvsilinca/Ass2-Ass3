package model.type;

import model.value.IValue;
import model.value.StrValue;

public class StrType implements IType {

    @Override
    public boolean equals(IType type) {
        return type instanceof StrType;
    }

    @Override
    public IValue getDefaultValue() {
        return new StrValue("") ;
    }

    public String toString(){
        return "StringType";
    }
}