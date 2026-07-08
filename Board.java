import java.util.*;

public class Board {

    private Piece[][] grid = new Piece[8][8];

    public Board() {
        setupPieces();
    }

    public Piece[][] getGrid() {
        return grid;
    }

    public void setupPieces() {
        for (int r = 0; r < 8; r++)
            Arrays.fill(grid[r], null);

        // BLACK
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 8; c++)
                if ((r + c) % 2 == 1)
                    grid[r][c] = new Piece(1);

        // RED
        for (int r = 5; r < 8; r++)
            for (int c = 0; c < 8; c++)
                if ((r + c) % 2 == 1)
                    grid[r][c] = new Piece(0);
    }
    
    public boolean isInside(int r, int c) {
        return r >= 0 && r < 8 && c >= 0 && c < 8;
    }

    public Piece getPiece(int r, int c) {
        return isInside(r, c) ? grid[r][c] : null;
    }

    public void setPiece(int r, int c, Piece p) {
        if (isInside(r, c))
            grid[r][c] = p;
    }

    

    
    public boolean isEmpty(int r, int c) {
        return isInside(r, c) && grid[r][c] == null;
    }

    public Board cloneBoard() {
        Board b = new Board();
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece p = grid[r][c];
                if (p != null) {
                    Piece copy = new Piece(p.getPlayer());
                    if (p.isKing()) copy.makeKing();
                    b.setPiece(r, c, copy);
                } else {
                    b.setPiece(r, c, null);
                }
            }
        }
        return b;
    }

    public boolean isValidMove(Move m, int player) {
        Piece p = getPiece(m.fromRow, m.fromCol);
        if (p == null || p.getPlayer() != player) return false;
        if (!isInside(m.toRow, m.toCol) || !isEmpty(m.toRow, m.toCol)) return false;

        int dr = m.toRow - m.fromRow;
        int dc = Math.abs(m.toCol - m.fromCol);
        // Normal move
        if (Math.abs(dr) == 1 && dc == 1) {
            if (p.isKing()) return true;
            return (player == 0 && dr == -1) || (player == 1 && dr == 1);
        }
        // Capture move
        return isCaptureMove(m);
    }
    public boolean isCaptureMove(Move m) {
        int dr = m.toRow - m.fromRow;
        int dc = m.toCol - m.fromCol;

        if (Math.abs(dr) != 2 || Math.abs(dc) != 2) return false;

        int midRow = (m.fromRow + m.toRow) / 2;
        int midCol = (m.fromCol + m.toCol) / 2;

        Piece jumped = getPiece(midRow, midCol);
        Piece mover = getPiece(m.fromRow, m.fromCol);

        return jumped != null && jumped.getPlayer() != mover.getPlayer();
    }

    public void applyMove(Move m) {
        Piece p = getPiece(m.fromRow, m.fromCol);

        if (isCaptureMove(m)) {
            int midRow = (m.fromRow + m.toRow) / 2;
            int midCol = (m.fromCol + m.toCol) / 2;
            setPiece(midRow, midCol, null);
        }

        setPiece(m.toRow, m.toCol, p);
        setPiece(m.fromRow, m.fromCol, null);

        // King promotion
        if ((p.getPlayer() == 0 && m.toRow == 0) ||
            (p.getPlayer() == 1 && m.toRow == 7)) {
            p.makeKing();
        }
    }

    public List<Move> getAllMoves(int player) {
        List<Move> allMoves = new ArrayList<>();
        List<Move> captures = new ArrayList<>();

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece p = getPiece(r, c);
                if (p != null && p.getPlayer() == player) {
                    List<Move> moves = getMovesForPiece(r, c);
                    for (Move m : moves) {
                        if (isCaptureMove(m)) captures.add(m);
                        else allMoves.add(m);
                    }
                }
            }
        }

        return !captures.isEmpty() ? captures : allMoves;
    }

    public List<Move> getMovesForPiece(int r, int c) {
        List<Move> moves = new ArrayList<>();
        Piece p = getPiece(r, c);
        if (p == null) return moves;

        int[] dirs = {-1, 1};
        for (int dr : dirs) {
            for (int dc : dirs) {
                // Normal move
                int newRow = r + dr;
                int newCol = c + dc;
                if ((p.isKing() || (p.getPlayer() == 0 && dr == -1) || (p.getPlayer() == 1 && dr == 1))
                        && isInside(newRow, newCol) && isEmpty(newRow, newCol)) {
                    moves.add(new Move(r, c, newRow, newCol));
                }
                // Capture move
                int capRow = r + 2 * dr;
                int capCol = c + 2 * dc;
                if ((p.isKing() || (p.getPlayer() == 0 && dr == -1) || (p.getPlayer() == 1 && dr == 1))
                        && isInside(capRow, capCol) && isEmpty(capRow, capCol)) {
                    Move m = new Move(r, c, capRow, capCol);
                    if (isCaptureMove(m)) moves.add(m);
                }
            }
        }
        return moves;
    }
    
    
}
