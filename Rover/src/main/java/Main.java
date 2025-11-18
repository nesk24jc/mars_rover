import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        
        List<Point> obstacles = new ArrayList<>();
        obstacles.add(new Point(10, 10));
        Grid mars = new Grid(100, 100, obstacles);

        
        Rover rover = new Rover(new Point(0, 0), Direction.NORD, mars);
        RoverController controller = new RoverController(rover);

        
        System.out.println(controller.execute("ffrff"));
    }
}