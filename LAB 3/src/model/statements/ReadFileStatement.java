package model.statements;

import exceptions.ExpressionException;
import exceptions.StatementException;
import model.expressions.IExpression;
import model.state.PrgState;
import model.type.IntType;
import model.type.StrType;
import model.value.IValue;
import model.value.IntValue;
import model.value.StrValue;

import java.io.BufferedReader;
import java.io.IOException;

public class ReadFileStatement implements IStatement {
    private IExpression expression;
    private String varName;
    public ReadFileStatement(IExpression exp, String varName) {
        this.expression = exp;
        this.varName = varName;
    }
    @Override
    public PrgState execute(PrgState state) throws StatementException, ExpressionException {
        if (!state.getSymTable().contains(varName)) {
            throw new StatementException("Variable " + varName + " not found in symbol table");
        }
        if (state.getSymTable().get(varName).getType().equals(new IntType())) {
            throw new StatementException("Variable " + varName + " is not of type int");
        }
        IValue evaluatedExpression = expression.evaluate(state.getSymTable());
        if (expression.evaluate(state.getSymTable()).getType().equals(new StrType())) {
            throw new StatementException("Expression " + expression.toString() + " is not of type int");
        }
        BufferedReader bufferedReader = state.getFileTable().get(((StrValue) evaluatedExpression));
        try {
            String fileLine = bufferedReader.readLine();
            if(fileLine == null) {
                fileLine = "0";
            }
            int intFileLine = Integer.parseInt(fileLine);
            state.getSymTable().insert(this.varName, new IntValue(intFileLine));
        }
        catch (IOException e) {
            throw new StatementException("Error reading from file");
        }
        return state;
    }

    @Override
    public String toString() {
        return "ReadFile(" + expression.toString() + ", " + varName + ")";
    }

    @Override
    public IStatement deepCopy() {
        return new ReadFileStatement(expression.deepCopy(), varName);
    }
}