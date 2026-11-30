package chess.board;

import chess.Color;
import chess.piece.PieceFactory;
import chess.piece.strategy.PieceStrategyFactory;
import chess.playCommand.PlayCommandFactory;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public final class SquareTest {
    private static final SquareFactory squareFactory = new SquareFactory();
    private static final PlayCommandFactory playCommandFactory = new PlayCommandFactory();
    private static final PieceStrategyFactory pieceStrategyFactory = new PieceStrategyFactory(playCommandFactory);
    private static final PieceFactory pieceFactory = new PieceFactory(pieceStrategyFactory);

    @Test
    public void testToString() {
        System.out.println(squareFactory.createWhite());
    }

    @Test
    public void testEmpty() {
        final Square square = squareFactory.createBlack();
        assertEquals(Optional.empty(), square.getPiece());
        assertThrows(NoSuchElementException.class, square::removePiece);
    }

    @Test
    public void testHasPiece() {
        final Square square = squareFactory.createWhite();
        square.placePiece(pieceFactory.createKing(Color.BLACK));
        assertTrue(square.hasPiece());
    }

    @Test
    public void testHasColoredPiece() {
        final Square square = squareFactory.createBlack();
        square.placePiece(pieceFactory.createKing(Color.WHITE));
        assertTrue(square.hasPiece(Color.WHITE));
        assertFalse(square.hasPiece(Color.BLACK));
        assertTrue(square.hasPiece(null));
    }
}
