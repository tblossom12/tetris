import java.awt.*;

public class TPiece extends Piece{
    public TPiece(){
        super(new Square[]{new Square(Color.yellow, new Point(4,0),true),
                        (new Square(Color.yellow, new Point(3,1), true)),
                        (new Square(Color.yellow, new Point(4,1), true)),
                        (new Square(Color.yellow, new Point(5,1), true))},
                new Square[]{new Square(Color.yellow, new Point(5,1),true),
                        (new Square(Color.yellow, new Point(4,0), true)),
                        (new Square(Color.yellow, new Point(4,1), true)),
                        (new Square(Color.yellow, new Point(4,2), true))},
                new Square[]{new Square(Color.yellow, new Point(4,2),true),
                        (new Square(Color.yellow, new Point(5,1), true)),
                        (new Square(Color.yellow, new Point(4,1), true)),
                        (new Square(Color.yellow, new Point(3,1), true))},
                new Square[]{new Square(Color.yellow, new Point(3,1),true),
                        (new Square(Color.yellow, new Point(4,2), true)),
                        (new Square(Color.yellow, new Point(4,1), true)),
                        (new Square(Color.yellow, new Point(4,0), true))});
    }
}
