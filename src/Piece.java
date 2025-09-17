import java.awt.*;

public abstract class Piece {
    public Square[][] getPieceConfigurations() {
        return pieceConfigurations;
    }
    private Square[][] pieceConfigurations;
    public Piece(Square[] rot0, Square[] rot1, Square[] rot2, Square[] rot3){
        pieceConfigurations = new Square[][]{rot0, rot1, rot2, rot3};
    }
}
