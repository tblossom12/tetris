import java.awt.*;

public class Square {
    private Color squareColor;
    private Point squareLoc;
    private boolean occupied;

    public Square(Color color, Point location, boolean occupied){
        squareColor = color;
        squareLoc = location;
        this.occupied=occupied;

    }

    public Point getSquareLoc() {
        return squareLoc;
    }

    public void setSquareLoc(Point squareLoc) {
        this.squareLoc = squareLoc;
    }

    public Color getSquareColor() {
        return squareColor;
    }

    public void setSquareColor(Color squareColor) {
        this.squareColor = squareColor;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }
}
