package Controller;

import exceptions.ControllerException;
import model.adt.MyIStack;
import model.state.PrgState;
import model.statements.IStatement;
import repository.MyIRepository;


public class Controller {

    private MyIRepository repo;

    public Controller( MyIRepository repo)
    {
        this.repo = repo;
    }

    public PrgState oneStep(PrgState state) throws ControllerException
    {
        try
        {
            MyIStack<IStatement> stack = state.getExecStack();
            IStatement currentstatement = stack.pop();
            return currentstatement.execute(state);
        }
        catch (Exception e)
        {
            throw new ControllerException(e.getMessage());
        }
    }

    public void allStep() throws ControllerException
    {
        try{
            PrgState state = repo.getCurrentState();
            this.repo.logPrgStateExec();;

            while(!state.getExecStack().isEmpty())
            {
                this.oneStep(state);
                this.repo.logPrgStateExec();

            }

        }
        catch (Exception error)
        {
            throw new ControllerException(error.getMessage());
        }
    }

    public void addState(PrgState state){
        this.repo.addState(state);
    }




}
