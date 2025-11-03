package view;

import Controller.Controller;
import exceptions.ControllerException;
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

import java.io.BufferedReader;
import java.util.Scanner;



public class View {

    private Controller controller;

    public View( Controller controller)
    {
        this.controller = controller;
    }

    public void display(){

        while (true) {

            MyIStack<IStatement> stack = new MyStack<IStatement>();
            MyIDictionary<String, IValue> symtbl = new MyDictionary<String, IValue>();
            MyIList<String> outputlist = new MyList<String>();
            MyIDictionary<StrValue, BufferedReader> filetbl = new MyDictionary<StrValue, BufferedReader>();



            System.out.println("1.Input a program\n2.Complete the execution of a program\n0.Exit:(\n");
            Scanner sc = new Scanner(System.in);
            int cmd = sc.nextInt();

            if( cmd == 1) {

                System.out.println("1.Choose a prebuilt program\n2.Write a program\n");
                int cmd2 = sc.nextInt();

                if (cmd2 == 1)
                {
                    System.out.println("1.Program1: int v; v=2;Print(v)\n" +
                            "2.Program2:int a;int b; a=2+3*5;b=a+1;Print(b)\n" +
                            "3.Program3:bool a; int v; a=true;(If a Then v=2 Else v=3);Print(v)");
                    int choice3 = sc.nextInt();

                    IStatement ex = null;


                    if (choice3 == 1)
                    {
                        ex = new CompStatement(
                                new VarDeclStatement("v",new IntType()),
                                new CompStatement(
                                        new AssignStatement("v",new ValueExpression(new IntValue(2))),
                                        new PrintStatement(new VariableExpression("v"))));

                    }
                    else if (choice3 == 2)
                    {
                        ex = new CompStatement(
                                new VarDeclStatement("a", new IntType()),
                                new CompStatement(
                                        new VarDeclStatement("b", new IntType()),
                                        new CompStatement
                                                (
                                                new AssignStatement
                                                        (
                                                        "a",
                                                        new ArithmeticalExpression
                                                                (
                                                                new ValueExpression(new IntValue(2)),
                                                                new ArithmeticalExpression
                                                                        (
                                                                        new ValueExpression(new IntValue(3)),
                                                                        new ValueExpression(new IntValue(5)),
                                                                        ArithmeticalOperation.MULTIPLY
                                                                        ),
                                                                ArithmeticalOperation.PLUS
                                                                )
                                                        ),
                                                new CompStatement
                                                        (
                                                        new AssignStatement
                                                                (
                                                                "b",
                                                                new ArithmeticalExpression
                                                                        (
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



                    }
                    else
                    {
                        ex = new CompStatement(
                                new VarDeclStatement("a", new BoolType()),
                                new CompStatement(
                                        new VarDeclStatement("v", new IntType()),
                                        new CompStatement(
                                                new AssignStatement(
                                                        "a",
                                                        new ValueExpression(new BoolValue(true))
                                                ),
                                                new CompStatement(
                                                        new IfStatement(
                                                                new VariableExpression("a"),
                                                                new AssignStatement(
                                                                        "v",
                                                                        new ValueExpression(new IntValue(2))
                                                                ),
                                                                new AssignStatement(
                                                                        "v",
                                                                        new ValueExpression(new IntValue(3))
                                                                )
                                                        ),
                                                        new PrintStatement(new VariableExpression("v"))
                                                )
                                        )
                                )
                        );

                    }
                    //stack.push(ex);
                    PrgState initstate = new PrgState(ex, stack, symtbl, outputlist, filetbl);
                    controller.addState(initstate);
                }
                //else


            }
            else if( cmd == 2 ) {
                try {
                    controller.allStep();
                } catch (ControllerException e) {
                    System.out.println(e.getMessage());
                }
                //System.out.println("Program ran successfully!\n");
                break;
            }
            else   if( cmd ==  0 ) {
                System.exit(0);
                break;
            }
            else
            {
                    System.out.println("Invalid choice");
                    break;
            }
        }
    }
}
