package chess.graphical;

import chess.board.Board;
import chess.board.Square;
import chess.event.Event;
import chess.event.EventBus;
import chess.event.EventType;
import chess.game.Game;
import chess.piece.Piece;
import chess.piece.PieceType;
import chess.player.GraphicalHumanPlayer;
import chess.player.IPlayer;
import chess.position.Position;
import chess.position.PositionFactory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.font.GlyphVector;

public final class BoardPanel extends JPanel {
    private static final java.awt.Color WHITE_BACKGROUND = new java.awt.Color(150, 150, 150);
    private static final java.awt.Color BLACK_BACKGROUND = new java.awt.Color(100, 150, 100);
    private static final java.awt.Color WHITE_FOREGROUND = new java.awt.Color(255, 255, 255);
    private static final java.awt.Color BLACK_FOREGROUND = new java.awt.Color(50, 50, 50);
    private static final Integer BOARD_WIDTH = 640;
    private static final Integer HEIGHT_WIDTH = 640;

    private final Board board;
    private final PositionFactory positionFactory;

    public BoardPanel(Game game, PositionFactory positionFactory) {
        this.board = game.getBoard();
        this.positionFactory = positionFactory;
        setPreferredSize(new Dimension(BOARD_WIDTH, HEIGHT_WIDTH));

        for (IPlayer player : game.getHumanPlayers()) {
            if (player instanceof GraphicalHumanPlayer graphicalHumanPlayer) {
                addMouseListenerForPlayer(graphicalHumanPlayer);
                addKeyListenerForPlayer(graphicalHumanPlayer);
            }
        }

        EventBus.getInstance().subscribe(EventType.BOARD_CHANGED, _ -> repaint());
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        final Graphics2D graphics2d = (Graphics2D) graphics;
        graphics2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        graphics2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        final int squareSize = squareSize();
        board.forEachPosition(position -> paintSquare(graphics2d, position, squareSize));
        graphics2d.dispose();
    }

    private void addMouseListenerForPlayer(GraphicalHumanPlayer graphicalHumanPlayer) {
        EventBus.getInstance().subscribe(EventType.POSITION_SELECTED, graphicalHumanPlayer);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent mouseEvent) {
                final Position position = positionFromCoordinate(mouseEvent.getX(), mouseEvent.getY());

                if (board.inBounds(position)) {
                    EventBus.getInstance().post(new Event.PositionSelected(position));
                }
            }
        });
    }

    private void addKeyListenerForPlayer(GraphicalHumanPlayer graphicalHumanPlayer) {
        EventBus.getInstance().subscribe(EventType.PROMOTION_REQUESTED, graphicalHumanPlayer);

        this.getInputMap().put(KeyStroke.getKeyStroke("R"), "promote rook");
        this.getInputMap().put(KeyStroke.getKeyStroke("K"), "promote knight");
        this.getInputMap().put(KeyStroke.getKeyStroke("B"), "promote bishop");
        this.getInputMap().put(KeyStroke.getKeyStroke("Q"), "promote queen");

        this.getActionMap().put("promote rook", getPromoteAction(PieceType.ROOK));
        this.getActionMap().put("promote knight", getPromoteAction(PieceType.KNIGHT));
        this.getActionMap().put("promote bishop", getPromoteAction(PieceType.BISHOP));
        this.getActionMap().put("promote queen", getPromoteAction(PieceType.QUEEN));
    }

    private AbstractAction getPromoteAction(PieceType pieceType) {
        return new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                final Point cursorCoordinate = getMousePosition();
                final Position position = positionFromCoordinate(cursorCoordinate.x, cursorCoordinate.y);
                if (board.inBounds(position)) {
                    EventBus.getInstance().post(new Event.PromotionRequested(position, pieceType));
                }
            }
        };
    }

    private Position positionFromCoordinate(int x, int y) {
        final int squareSize = squareSize();
        return positionFactory.createRaw(x / squareSize, board.getHeight() - (y / squareSize) - 1);
    }

    private Integer squareSize() {
        return Math.min(getWidth() / board.getWidth(), getHeight() / board.getHeight());
    }

    private void paintSquare(Graphics2D graphics2d, Position position, int squareSize) {
        final Square square = board.getSquare(position);
        final int x = position.col() * squareSize;
        final int y = (board.getHeight() - position.row() - 1) * squareSize;

        graphics2d.setColor(switch (square.getColor()) {
            case WHITE -> WHITE_BACKGROUND;
            case BLACK -> BLACK_BACKGROUND;
        });
        graphics2d.fillRect(x, y, squareSize, squareSize);

        board.getPiece(position)
                .ifPresent(value -> paintPiece(graphics2d, value, squareSize, x, y));
    }

    private void paintPiece(Graphics2D graphics2d, Piece piece, int squareSize, int x, int y) {
        final Font font = new Font(Font.SANS_SERIF, Font.PLAIN, (int) (squareSize * 0.8));
        final GlyphVector glyph = font.createGlyphVector(graphics2d.getFontRenderContext(), piece.getGlyph());
        final Rectangle bounds = glyph.getPixelBounds(graphics2d.getFontRenderContext(), 0, 0);
        final float glyphX = x + (squareSize - bounds.width) / 2f - bounds.x;
        final float glyphY = y + (squareSize - bounds.height) / 2f - bounds.y;
        final Shape outline = glyph.getOutline(glyphX, glyphY);

        graphics2d.setColor(switch (piece.getColor()) {
            case WHITE -> WHITE_FOREGROUND;
            case BLACK -> BLACK_FOREGROUND;
        });
        graphics2d.fill(outline);
    }
}
