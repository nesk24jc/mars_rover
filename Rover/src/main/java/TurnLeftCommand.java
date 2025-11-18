
public class TurnLeftCommand implements Command {
    public boolean execute(Rover rover) { rover.turnLeft(); return true; }
}
