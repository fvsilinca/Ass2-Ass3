package view.commands;

import Controller.Controller;

public class RunExampleCmd extends Command{

    private Controller controller;
    public RunExampleCmd(String key, String description, Controller controller)
    {
        super(key, description);
        this.controller = controller;
    }


    public void execute()
    {
        try {
            controller.allStep();
        }
        catch (Exception error)
        {
            System.out.println(error.getMessage());
        }
    }



}
