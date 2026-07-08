public class Main {

    public static void main(String[] args) {

        Board board = new Board();

        AIEngine ai = new AIEngine();

        System.out.println("Board initialized.");

        Piece[][] grid = board.getGrid();
        int red = 0, black = 0;

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                if (grid[r][c] != null) {
                    if (grid[r][c].getPlayer() == 0) red++;
                    else black++;
                }
            }
        }

        System.out.println("RED pieces: " + red);
        System.out.println("BLACK pieces: " + black);

        javax.swing.SwingUtilities.invokeLater(() -> new CheckersGUI(board, ai));
    }
}
