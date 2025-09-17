import java.awt.*;

public class LPiece extends Piece{
    public LPiece(){
        super(new Square[]{new Square(Color.magenta, new Point(4,0),true),
                        (new Square(Color.magenta, new Point(4,1), true)),
                        (new Square(Color.magenta, new Point(4,2), true)),
                        (new Square(Color.magenta, new Point(5,2), true))},
                new Square[]{new Square(Color.magenta, new Point(5,1),true),
                        (new Square(Color.magenta, new Point(4,1), true)),
                        (new Square(Color.magenta, new Point(3,1), true)),
                        (new Square(Color.magenta, new Point(3,2), true))},
                new Square[]{new Square(Color.magenta, new Point(4,2),true),
                        (new Square(Color.magenta, new Point(4,1), true)),
                        (new Square(Color.magenta, new Point(4,0), true)),
                        (new Square(Color.magenta, new Point(3,0), true))},
                new Square[]{new Square(Color.magenta, new Point(3,1),true),
                        (new Square(Color.magenta, new Point(4,1), true)),
                        (new Square(Color.magenta, new Point(5,1), true)),
                        (new Square(Color.magenta, new Point(5,0), true))});
        }

    }

