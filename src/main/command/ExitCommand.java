package main.command;

public class ExitCommand implements Command {

    @Override
    public boolean execute() {
        System.out.println("Exiting Clinical Operations Assistant.");
        return false;
    }
}