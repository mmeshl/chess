package chess;

import chess.board.BoardFactory;
import chess.graphical.ChessFrame;

import javax.swing.*;

public final class ChessApp {
    private static final BoardFactory boardFactory = new BoardFactory();

    static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ChessFrame(boardFactory.createStandardBoard()).setVisible(true);
        });
    }
}

