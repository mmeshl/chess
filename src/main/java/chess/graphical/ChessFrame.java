package chess.graphical;

import chess.board.Board;

import javax.swing.*;

public final class ChessFrame extends JFrame {
    public ChessFrame(Board board) {
        super("Chess");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(640, 640);
        add(new BoardPanel(board));
        setLocationRelativeTo(null);
    }
}
