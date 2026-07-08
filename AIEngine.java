import java.util.ArrayList;
import java.util.List;

public class AIEngine {

    public int switchPlayer(int player) {
        return 1 - player;
    }

    public int evaluateBoard(Board b) {
        int redPieces = 0;
        int blackPieces = 0;
        int redKings = 0;
        int blackKings = 0;

        Piece[][] grid = b.getGrid();
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[r].length; c++) {
                Piece p = grid[r][c];
                if (p != null) {
                    if (p.getPlayer() == 0) { // RED
                        redPieces++;
                        if (p.isKing()) redKings++;
                    } else { // BLACK
                        blackPieces++;
                        if (p.isKing()) blackKings++;
                    }
                }
            }
        }

        int pieceWeight = 10;
        int kingWeight = 15;

        int score = 0;
        score += (blackPieces - redPieces) * pieceWeight;
        score += (blackKings - redKings) * kingWeight;

        return score;
    }

    public List<Board> generateChildren(Board b, int player) {
        List<Board> children = new ArrayList<>();
        List<Move> moves = b.getAllMoves(player);

        for (int i = 0; i < moves.size(); i++) {
            Move m = moves.get(i);
            Board tempBoard = b.cloneBoard();
            tempBoard.applyMove(m);
            children.add(tempBoard);
        }

        return children;
    }

    private boolean isOver(Board b, int player) {
        return b.getAllMoves(player).isEmpty();
    }
public int minimax(Board b, int player, int depth, boolean maximizing) {
    if (depth == 0 || isOver(b, player)) {
        return evaluateBoard(b);
    }

    List<Board> children = generateChildren(b, player);

    if (maximizing) {
        int bestScore = Integer.MIN_VALUE;

        for (Board child : children) 
        {
            int score = minimax(child, switchPlayer(player), depth - 1, false);
            if (score > bestScore) 
            {
                bestScore = score;
            }
        }

        return bestScore;
    } else {
        int bestScore = Integer.MAX_VALUE;

        for (Board child : children) 
        {
            int score = minimax(child, switchPlayer(player), depth - 1, true);
            if (score < bestScore) 
            {
                bestScore = score;
            }
        }

        return bestScore;
    }
}

public Move getBestMove(Board board, int player, int depth){
    List<Move> moves = board.getAllMoves(player);
    Move bestMove = null;
    int bestScore = Integer.MIN_VALUE;

    for (Move move : moves) 
    {
        Board tempBoard = board.cloneBoard();
        tempBoard.applyMove(move);

        int score = minimax(tempBoard, switchPlayer(player), depth - 1, false);

        if (score > bestScore)
        {
            bestScore = score;
            bestMove = move;
        }
    }

    return bestMove;
}
}
