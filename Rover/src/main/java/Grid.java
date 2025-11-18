import java.util.List;

public class Grid {
    private final int width;
    private final int height;
    private final List<Point> obstacles;

    public Grid(int width, int height, List<Point> obstacles) {
        this.width = width;
        this.height = height;
        this.obstacles = obstacles;
    }

    public Point normalize(Point p) {
        int x = (p.getX() % width + width) % width;
        int y = (p.getY() % height + height) % height;
        return new Point(x, y);
    }

    public boolean hasObstacle(Point p) {
        return obstacles.contains(p);
    }
}