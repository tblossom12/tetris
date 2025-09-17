import java.awt.*;

public class SPiece extends Piece{
    public SPiece(){
        super(new Square[]{new Square(Color.blue, new Point(4,0),true),
                        (new Square(Color.blue, new Point(4,1), true)),
                        (new Square(Color.blue, new Point(5,1), true)),
                        (new Square(Color.blue, new Point(5,2), true))},
                new Square[]{new Square(Color.blue, new Point(5,0),true),
                        (new Square(Color.blue, new Point(4,0), true)),
                        (new Square(Color.blue, new Point(4,1), true)),
                        (new Square(Color.blue, new Point(3,1), true))},
                new Square[]{new Square(Color.blue, new Point(4,0),true),
                        (new Square(Color.blue, new Point(4,1), true)),
                        (new Square(Color.blue, new Point(5,1), true)),
                        (new Square(Color.blue, new Point(5,2), true))},
                new Square[]{new Square(Color.blue, new Point(5,0),true),
                        (new Square(Color.blue, new Point(4,0), true)),
                        (new Square(Color.blue, new Point(4,1), true)),
                        (new Square(Color.blue, new Point(3,1), true))});
    }
}
