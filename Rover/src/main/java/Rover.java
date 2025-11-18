

public class Rover {
    private Point position;
    private Direction direction;
    private final Grid grid;

    public Rover(Point position, Direction direction, Grid grid) {
        this.position = position;
        this.direction = direction;
        this.grid = grid;
    }

    public void turnLeft() { this.direction = direction.turnLeft(); }
    public void turnRight() { this.direction = direction.turnRight(); }

    
    public boolean move(int directionStep) {
        int nextX = direction.getDx() * directionStep;
        int nextY = direction.getDy() * directionStep;

        Point potentialPosition = position.add(nextX, nextY);
        potentialPosition = grid.normalize(potentialPosition);

        if (grid.hasObstacle(potentialPosition)) {
            return false; 
        }
        this.position = potentialPosition;
        return true; 
    }

    @Override
    public String toString() { return "Rover en " + position + " face " + direction; }
}