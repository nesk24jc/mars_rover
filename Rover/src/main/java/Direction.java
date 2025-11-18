public enum Direction {
    NORD(0, 1),
    EST(1, 0),
    SUD(0, -1),
    OUEST(-1, 0);

    private final int dx;
    private final int dy;

    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    
    public Direction turnLeft() {
        
        int index = (this.ordinal() + 3) % 4; 
        return values()[index];
    }

    public Direction turnRight() {
        int index = (this.ordinal() + 1) % 4;
        return values()[index];
    }

    public int getDx() { return dx; }
    public int getDy() { return dy; }
}