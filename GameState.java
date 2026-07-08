public class GameState {
    private Board board;
    private int currentPlayer;

    public GameState(Board board, int currentPlayer) {
        this.board = board.cloneBoard(); // clone to avoid reference issues
        this.currentPlayer = currentPlayer;
    }

    public Board getBoard() {
        return board.cloneBoard(); // return a clone for safety
    }

    public int getCurrentPlayer() {
        return currentPlayer;
    }
}

class StackNode {
    GameState state;
    StackNode next;

    StackNode(GameState state) {
        this.state = state;
    }
}

