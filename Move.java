public class Move {
    
    int fromRow;
    int fromCol;
    int toRow;
    int toCol;
    Piece CaptPiece;

    public Move(int fromRow, int fromCol, int toRow, int toCol) {
        this.fromRow = fromRow;
        this.fromCol = fromCol;
        this.toRow = toRow;
        this.toCol = toCol;
    }
    public int getFromRow() {
        return fromRow;
    }

    public int getFromCol() {
        return fromCol;
    }

    public int getToRow() {
        return toRow;
    }

    public int getToCol() {
        return toCol;
    }

    public Piece getCaptPiece() {
        return CaptPiece;
    }

    public void setCaptPiece(Piece CaptPiece) {
        this.CaptPiece = CaptPiece;
    }
}

