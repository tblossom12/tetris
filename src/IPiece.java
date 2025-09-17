import java.awt.*;

public class IPiece extends Piece{

    public IPiece() {
        super(new Square[]{new Square(Color.green, new Point(4,0),true),
                        (new Square(Color.green, new Point(4,1), true)),
                        (new Square(Color.green, new Point(4,2), true)),
                        (new Square(Color.green, new Point(4,3), true))},
                new Square[]{new Square(Color.green, new Point(3,1),true),
                        (new Square(Color.green, new Point(4,1), true)),
                        (new Square(Color.green, new Point(5,1), true)),
                        (new Square(Color.green, new Point(6,1), true))},
                new Square[]{new Square(Color.green, new Point(5,0),true),
                        (new Square(Color.green, new Point(5,1), true)),
                        (new Square(Color.green, new Point(5,2), true)),
                        (new Square(Color.green, new Point(5,3), true))},
                new Square[]{new Square(Color.green, new Point(3,2),true),
                        (new Square(Color.green, new Point(4,2), true)),
                        (new Square(Color.green, new Point(5,2), true)),
                        (new Square(Color.green, new Point(6,2), true))});
        }

    }

