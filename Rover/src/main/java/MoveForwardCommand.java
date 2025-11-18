

public class MoveForwardCommand implements Command {
    public boolean execute(Rover rover) { return rover.move(1); }
}

