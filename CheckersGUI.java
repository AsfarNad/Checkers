import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CheckersGUI extends JFrame {

    private Board board;
    private AIEngine ai;
    private JPanel[][] cells = new JPanel[8][8];

    private Piece selectedPiece = null;
    private int selectedRow = -1;
    private int selectedCol = -1;

    private int currentPlayer = 0; // 0 = RED (human), 1 = BLACK (AI)

    private GameStateStack undoStack = new GameStateStack();
    private GameStateStack redoStack = new GameStateStack();

    // Captured lists
    private CapturedList redCaptured = new CapturedList();
    private CapturedList blackCaptured = new CapturedList();

    public CheckersGUI(Board board, AIEngine ai) {
        this.board = board;
        this.ai = ai;

        setTitle("Checkers");
        setSize(650, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel boardPanel = new JPanel(new GridLayout(8, 8));
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                JPanel cell = new JPanel(new BorderLayout());
                cell.setBackground((r + c) % 2 == 0 ? Color.LIGHT_GRAY : Color.DARK_GRAY);

                final int row = r;
                final int col = c;
                cell.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        handleCellClick(row, col);
                    }
                });

                cells[r][c] = cell;
                boardPanel.add(cell);
            }
        }
        add(boardPanel, BorderLayout.CENTER);

        JPanel controls = new JPanel();
        JButton undoBtn = new JButton("Undo");
        JButton redoBtn = new JButton("Redo");
        undoBtn.addActionListener(e -> undoMove());
        redoBtn.addActionListener(e -> redoMove());
        controls.add(undoBtn);
        controls.add(redoBtn);
        add(controls, BorderLayout.SOUTH);

        refreshBoard();
        setVisible(true);
    }

    private void handleCellClick(int row, int col) {
        Piece clickedPiece = board.getPiece(row, col);

        if (selectedPiece == null) {
            if (clickedPiece != null && clickedPiece.getPlayer() == currentPlayer) {
                selectedPiece = clickedPiece;
                selectedRow = row;
                selectedCol = col;
                highlightValidMoves(selectedPiece, row, col);
            }
            return;
        }

        Move move = new Move(selectedRow, selectedCol, row, col);
        if (board.isValidMove(move, currentPlayer)) {
            undoStack.push(new GameState(board.cloneBoard(), currentPlayer));
            redoStack.clear();

            if (board.isCaptureMove(move)) {
                int midRow = (move.fromRow + move.toRow) / 2;
                int midCol = (move.fromCol + move.toCol) / 2;
                Piece captured = board.getPiece(midRow, midCol);

                if (captured != null) {
                    if (captured.getPlayer() == 0) {
                        redCaptured.add(captured);
                    } else {
                        blackCaptured.add(captured);
                    }
                }
            }

            board.applyMove(move);

            clearHighlights();
            selectedPiece = null;
            refreshBoard();
            checkGameOver();

            currentPlayer = 1 - currentPlayer;

            if (currentPlayer == 1) {
                SwingUtilities.invokeLater(this::makeAIMove);
            }

        } else {
            clearHighlights();
            selectedPiece = null;
        }
    }

    private void makeAIMove() {
        Move aiMove = ai.getBestMove(board, 1, 4);
        if (aiMove != null) {
            undoStack.push(new GameState(board.cloneBoard(), currentPlayer));
            redoStack.clear();

            if (board.isCaptureMove(aiMove)) {
                int midRow = (aiMove.fromRow + aiMove.toRow) / 2;
                int midCol = (aiMove.fromCol + aiMove.toCol) / 2;
                Piece captured = board.getPiece(midRow, midCol);

                if (captured != null) {
                    if (captured.getPlayer() == 0) {
                        redCaptured.add(captured);
                    } else {
                        blackCaptured.add(captured);
                    }
                }
            }

            board.applyMove(aiMove);
            refreshBoard();
            checkGameOver();
        }
        currentPlayer = 0;
    }

    private void highlightValidMoves(Piece piece, int r, int c) {
        for (Move m : board.getAllMoves(piece.getPlayer())) {
            if (m.fromRow == r && m.fromCol == c) {
                cells[m.toRow][m.toCol].setBackground(Color.GREEN);
            }
        }
    }

    private void clearHighlights() {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                cells[r][c].setBackground((r + c) % 2 == 0 ? Color.LIGHT_GRAY : Color.DARK_GRAY);
            }
        }
    }

    private void refreshBoard() {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                JPanel cell = cells[r][c];
                cell.removeAll();
                Piece p = board.getPiece(r, c);
                if (p != null) cell.add(createPieceView(p));
                cell.revalidate();
                cell.repaint();
            }
        }
    }

    private JComponent createPieceView(Piece p) {
        return new JComponent() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(p.getColor());
                g.fillOval(10, 10, getWidth() - 20, getHeight() - 20);
                if (p.isKing()) {
                    g.setColor(Color.YELLOW);
                    g.drawString("K", getWidth() / 2 - 4, getHeight() / 2 + 4);
                }
            }

            @Override
            public Dimension getPreferredSize() {
                return new Dimension(80, 80);
            }
        };
    }

    private void undoMove() {
        if (!undoStack.isEmpty()) {
            redoStack.push(new GameState(board.cloneBoard(), currentPlayer));
            GameState prev = undoStack.pop();
            board = prev.getBoard();
            currentPlayer = prev.getCurrentPlayer();
            refreshBoard();
        }
    }

    private void redoMove() {
        if (!redoStack.isEmpty()) {
            undoStack.push(new GameState(board.cloneBoard(), currentPlayer));
            GameState next = redoStack.pop();
            board = next.getBoard();
            currentPlayer = next.getCurrentPlayer();
            refreshBoard();
        }
    }

    private void checkGameOver() {
    if (redCaptured.count(0) == 12) {
        JOptionPane.showMessageDialog(this, "You lose!");
    } else if (blackCaptured.count(1) == 12) {
        JOptionPane.showMessageDialog(this, "You win!");
    }
}

}
