package repository;

import exceptions.RepoException;
import model.state.PrgState;

public interface MyIRepository {

    PrgState getCurrentState() throws RepoException;

    void addState(PrgState state);
    void logPrgStateExec() throws RepoException;


}
