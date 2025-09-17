import java.awt.*;

public class OPiece extends Piece{

//all rotations the same for OPiece
    public OPiece(){
        super(new Square[]{new Square(Color.cyan, new Point(4,0),true),
                        (new Square(Color.cyan, new Point(5,0), true)),
                        (new Square(Color.cyan, new Point(4,1), true)),
                        (new Square(Color.cyan, new Point(5,1), true))},
                new Square[]{new Square(Color.cyan, new Point(4,0),true),
                        (new Square(Color.cyan, new Point(5,0), true)),
                        (new Square(Color.cyan, new Point(4,1), true)),
                        (new Square(Color.cyan, new Point(5,1), true))},
                new Square[]{new Square(Color.cyan, new Point(4,0),true),
                        (new Square(Color.cyan, new Point(5,0), true)),
                        (new Square(Color.cyan, new Point(4,1), true)),
                        (new Square(Color.cyan, new Point(5,1), true))},
                new Square[]{new Square(Color.cyan, new Point(4,0),true),
                        (new Square(Color.cyan, new Point(5,0), true)),
                        (new Square(Color.cyan, new Point(4,1), true)),
                        (new Square(Color.cyan, new Point(5,1), true))});
        }
    }
