import java.util.HashMap;
import java.util.Map;

public class RoverController {
    private final Rover rover;
    private final Map<Character, Command> commands;

    public RoverController(Rover rover) {
        this.rover = rover;
        this.commands = new HashMap<>();
        commands.put('f', new MoveForwardCommand());
        commands.put('b', new MoveBackwardCommand());
        commands.put('l', new TurnLeftCommand());
        commands.put('r', new TurnRightCommand());
    }

    public String execute(String commandString) {
        for (char c : commandString.toCharArray()) {
            Command cmd = commands.get(c);
            if (cmd != null) {
                
                if (!cmd.execute(rover)) {
                    return "Séquence avortée : Obstacle détecté ! État final : " + rover;
                }
            }
        }
        return "Succès : " + rover;
    }
}