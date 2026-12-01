package chess.graphical;

import chess.board.Board;
import chess.board.Square;
import chess.position.Position;

import javax.swing.*;
import java.awt.*;

public final class BoardPanel extends JPanel {
    private static final java.awt.Color WHITE_BACKGROUND = new java.awt.Color(150, 150, 150);
    private static final java.awt.Color BLACK_BACKGROUND = new java.awt.Color(100, 150, 100);
    private static final java.awt.Color WHITE_FOREGROUND = new java.awt.Color(255, 255, 255);
    private static final java.awt.Color BLACK_FOREGROUND = new java.awt.Color(50, 50, 50);
    private static final Integer BOARD_WIDTH = 640;
    private static final Integer HEIGHT_WIDTH = 640;

    private final Board board;

    public BoardPanel(Board board) {
        this.board = board;

        setPreferredSize(new Dimension(BOARD_WIDTH, HEIGHT_WIDTH));
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        final Graphics2D graphics2d = (Graphics2D) graphics;
        graphics2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        board.forEachPosition(position -> paintSquare(graphics2d, position));
        graphics2d.dispose();
    }

    private Integer squareSize() {
        return Math.min(getWidth() / board.getWidth(), getHeight() / board.getHeight());
    }

    private void paintSquare(Graphics2D graphics2d, Position position) {
        final Square square = board.getSquare(position);
        final int squareSize = squareSize();
        final int x = position.col() * squareSize;
        final int y = (board.getHeight() - position.row() - 1) * squareSize;

        graphics2d.setColor(switch (square.getColor()) {
            case WHITE -> WHITE_BACKGROUND;
            case BLACK -> BLACK_BACKGROUND;
        });

        graphics2d.fillRect(x, y, squareSize, squareSize);
    }
}
