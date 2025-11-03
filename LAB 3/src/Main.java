import Controller.Controller;
import repository.MyRepository;
import view.View;


public class Main {
//    private static final IStatement ex1;
//
//    static {
//        ex1 = new CompStatement(
//                new VarDeclStatement("v", new IntType()),
//                new CompStatement(
//                        new AssignStatement("v", new ValueExpression(new IntValue(2))),
//                        new PrintStatement(new VariableExpression("v"))
//                )
//        );
//    }

    public static void main(String[] args) {

        MyRepository repo = new MyRepository(("logFile.txt"));

        Controller controller = new Controller(repo);

        View view = new View(controller);

        view.display();;


    }
//        try {
//            PrgState prg1 = new PrgState(ex1, new MyStack<IStatement>(), new MyDictionary<String, IValue>(),
//                    new MyList<String>(), new MyDictionary<StrValue, BufferedReader>());
//
//            MyIRepository repo = new MyRepository("logFile.txt");
//            repo.addState(prg1);
//
//            Controller controller1 = new Controller(repo);
//
//            TextMenu textMenu = new TextMenu();
//            textMenu.addCommand(new ExitCommand("0", "Exit"));
//            textMenu.addCommand(new RunExampleCmd("1", ex1.toString(), controller1));
//
//            textMenu.show();
//
//        } catch (Exception exception) {
//            System.out.println(exception.getMessage());
//        }
//    }
}
