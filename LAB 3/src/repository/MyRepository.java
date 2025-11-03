package repository;

import exceptions.RepoException;
import model.state.PrgState;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class MyRepository implements MyIRepository
{
    private List<PrgState> instances;
    private int currentPrgState = 0;
    private String logFilePath;

    public MyRepository(String logFilePath)
    {
        instances = new ArrayList<PrgState>();
        this.logFilePath = logFilePath;
    }

    public MyRepository( List<PrgState> inst, String logFilePath )
    {
        this.logFilePath = logFilePath;
        this.instances = inst;
    }

    public List<PrgState> getInstances()
    {
        return instances;
    }


    public PrgState getCurrentState() throws RepoException {
        if( instances.isEmpty() )
            throw new RepoException("There is no current state!\n");
        return instances.get(currentPrgState);
    }


    public void addState(PrgState state) {
        instances.add( currentPrgState, state);
    }


    public void logPrgStateExec() throws RepoException {

        try
        {
            PrintWriter printWriterter = new PrintWriter( new BufferedWriter( new FileWriter( logFilePath, true )));
            printWriterter.println(this.getCurrentState());
            printWriterter.close();
        }
        catch(IOException error)
        {
            throw new RepoException(error.getMessage());
        }


    }
}
