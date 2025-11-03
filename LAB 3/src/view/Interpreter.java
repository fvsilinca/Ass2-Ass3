package view;//package view;

import model.adt.*;
import model.expressions.ArithmeticalExpression;
import model.expressions.ArithmeticalOperation;
import model.expressions.ValueExpression;
import model.expressions.VariableExpression;
import model.state.PrgState;
import model.statements.*;
import model.type.BoolType;
import model.type.IntType;
import model.value.BoolValue;
import model.value.IValue;
import model.value.IntValue;
import model.value.StrValue;
import view.commands.ExitCommand;
import view.commands.RunExampleCmd;
import repository.MyRepository;
import Controller.Controller;

import java.io.BufferedReader;

public class Interpreter {

    // Define the example statements
    Controller controller;
    MyIStack<IStatement> stack = new MyStack<IStatement>();
    MyIDictionary<String, IValue> symtbl = new MyDictionary<String, IValue>();
    MyIList<String> outputlist = new MyList<String>();
    MyIDictionary<StrValue, BufferedReader> filetbl = new MyDictionary<StrValue, BufferedReader>();

    private final IStatement example1 = new CompStatement(
            new VarDeclStatement("v", new IntType()),
            new CompStatement(
                    new AssignStatement("v", new ValueExpression(new IntValue(2))),
                    new PrintStatement(new VariableExpression("v"))
            )
    );

    PrgState initstate = new PrgState(example1, stack, symtbl, outputlist, filetbl);

    private final IStatement example2 = new CompStatement(
            new VarDeclStatement("a", new IntType()),
            new CompStatement(
                    new VarDeclStatement("b", new IntType()),
                    new CompStatement(
                            new AssignStatement(
                                    "a",
                                    new ArithmeticalExpression(
                                            new ValueExpression(new IntValue(2)),
                                            new ArithmeticalExpression(
                                                    new ValueExpression(new IntValue(3)),
                                                    new ValueExpression(new IntValue(5)),
                                                    ArithmeticalOperation.MULTIPLY
                                            ),
                                            ArithmeticalOperation.PLUS
                                    )
                            ),
                            new CompStatement(
                                    new AssignStatement(
                                            "b",
                                            new ArithmeticalExpression(
                                                    new VariableExpression("a"),
                                                    new ValueExpression(new IntValue(1)),
                                                    ArithmeticalOperation.PLUS
                                            )
                                    ),
                                    new PrintStatement(new VariableExpression("b"))
                            )
                    )
            )
    );

    private final IStatement example3 = new CompStatement(
            new VarDeclStatement("a", new BoolType()),
            new CompStatement(
                    new VarDeclStatement("v", new IntType()),
                    new CompStatement(
                            new AssignStatement("a", new ValueExpression(new BoolValue(true))),
                            new CompStatement(
                                    new IfStatement(
                                            new VariableExpression("a"),
                                            new AssignStatement("v", new ValueExpression(new IntValue(2))),
                                            new AssignStatement("v", new ValueExpression(new IntValue(3)))
                                    ),
                                    new PrintStatement(new VariableExpression("v"))
                            )
                    )
            )
    );
}
