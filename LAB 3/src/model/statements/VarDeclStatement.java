package model.statements;

import exceptions.ExpressionException;
import exceptions.StatementException;
import model.state.PrgState;
import model.type.IType;

public class VarDeclStatement implements IStatement {

    private String name;
    private IType type;

    public VarDeclStatement( String name, IType type )
    {
        this.name = name;
        this.type = type;
    }

    public PrgState execute(PrgState state) throws StatementException
    {
        if(state.getSymTable().contains(this.name)) throw new StatementException("A variable with this name exists already!\n");
        state.getSymTable().insert(this.name, this.type.getDefaultValue());
        return state;
    }

    public IStatement deepCopy() {
        return new VarDeclStatement(name, type);
    }

    @Override
    public String toString() {
        return this.type.toString() + " " + this.name;
    }

}
