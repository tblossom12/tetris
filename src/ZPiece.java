import java.awt.*;

public class ZPiece extends Piece{
    public ZPiece(){
        super(new Square[]{new Square(Color.orange, new Point(5,0),true),
                        (new Square(Color.orange, new Point(5,1), true)),
                        (new Square(Color.orange, new Point(4,1), true)),
                        (new Square(Color.orange, new Point(4,2), true))},
                new Square[]{new Square(Color.orange, new Point(4,0),true),
                        (new Square(Color.orange, new Point(5,0), true)),
                        (new Square(Color.orange, new Point(5,1), true)),
                        (new Square(Color.orange, new Point(6,1), true))},
                new Square[]{new Square(Color.orange, new Point(5,0),true),
                        (new Square(Color.orange, new Point(5,1), true)),
                        (new Square(Color.orange, new Point(4,1), true)),
                        (new Square(Color.orange, new Point(4,2), true))},
                new Square[]{new Square(Color.orange, new Point(4,0),true),
                        (new Square(Color.orange, new Point(5,0), true)),
                        (new Square(Color.orange, new Point(5,1), true)),
                        (new Square(Color.orange, new Point(6,1), true))});
    }
}
