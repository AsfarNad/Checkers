import java.awt.Color;

public class Piece {

    private int player;      // 0 = RED, 1 = BLACK
    private boolean isKing = false;

    private static final Color RED_COLOR = Color.RED;
    private static final Color BLACK_COLOR = Color.BLACK;

    public Piece(int player) {
        this.player = player;
    }

    // Make this piece a king
    public void makeKing() {
        isKing = true;
    }

    // Check if piece is a king
    public boolean isKing() {
        return isKing;
    }

    // Get player
    public int getPlayer() {
        return player;
    }

    public Color getColor() {
        Color baseColor = (player == 1) ? BLACK_COLOR : RED_COLOR;
        return isKing ? baseColor.brighter() : baseColor;
    }
}
