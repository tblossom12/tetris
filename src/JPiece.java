import java.awt.*;

public class JPiece extends Piece{
    public JPiece() {
        super(new Square[]{new Square(Color.red, new Point(5, 0), true),
                        (new Square(Color.red, new Point(5, 1), true)),
                        (new Square(Color.red, new Point(5, 2), true)),
                        (new Square(Color.red, new Point(4, 2), true))},
                new Square[]{new Square(Color.red, new Point(6, 1), true),
                        (new Square(Color.red, new Point(5, 1), true)),
                        (new Square(Color.red, new Point(4, 1), true)),
                        (new Square(Color.red, new Point(4, 0), true))},
                new Square[]{new Square(Color.red, new Point(5, 2), true),
                        (new Square(Color.red, new Point(5, 1), true)),
                        (new Square(Color.red, new Point(5, 0), true)),
                        (new Square(Color.red, new Point(6, 0), true))},
                new Square[]{new Square(Color.red, new Point(4, 1), true),
                        (new Square(Color.red, new Point(5, 1), true)),
                        (new Square(Color.red, new Point(6, 1), true)),
                        (new Square(Color.red, new Point(6, 2), true))});
    }
    }

