
public class TurnRightCommand implements Command {
    public boolean execute(Rover rover) { rover.turnRight(); return true; }
}
