import java.util.*;

public class GameManager {
    private Board board;
    private CapturedList capturedList;
    private int currentPlayer;
    private Piece forcedPiece;
    private int forcedRow, forcedCol;

    public GameManager() {
        board = new Board();
        capturedList = new CapturedList();
        currentPlayer = 0;
        forcedPiece = null;
        forcedRow = forcedCol = -1;
    }

    public void startGame() {
        Scanner sc = new Scanner(System.in);

        while (!isGameOver()) {
            System.out.println((currentPlayer == 0 ? "RED" : "BLACK") + "'s turn");

            List<Move> validMoves = getValidMoves();
            if (validMoves.isEmpty()) break;

            System.out.println("Enter move: fromRow fromCol toRow toCol");
            int fromRow = sc.nextInt();
            int fromCol = sc.nextInt();
            int toRow = sc.nextInt();
            int toCol = sc.nextInt();

            Move move = new Move(fromRow, fromCol, toRow, toCol);
            if (validMoves.contains(move)) {
                playMove(move);
            } else {
                System.out.println("Invalid move, try again.");
            }
        }

        System.out.println("Winner: " + (currentPlayer == 0 ? "BLACK" : "RED"));
        sc.close();
    }

    public void playMove(Move m) {
        Piece piece = board.getPiece(m.fromRow, m.fromCol);

        // Capture check
        boolean isCapture = board.isCaptureMove(m);
        if (isCapture) {
            int midRow = (m.fromRow + m.toRow) / 2;
            int midCol = (m.fromCol + m.toCol) / 2;
            Piece jumped = board.getPiece(midRow, midCol);
            board.setPiece(midRow, midCol, null);
            capturedList.add(jumped);
        }

        board.applyMove(m);

    }

    public List<Move> getValidMoves() {
    return board.getAllMoves(currentPlayer);
}
    private void switchTurn() {
        currentPlayer = 1 - currentPlayer;
    }

    public boolean isGameOver() {
        return board.getAllMoves(currentPlayer).isEmpty();
    }
}
