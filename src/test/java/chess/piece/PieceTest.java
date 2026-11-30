package chess.piece;

import chess.Color;
import chess.position.Position;
import chess.position.PositionFactory;
import chess.board.Board;
import chess.board.BoardFactory;
import chess.board.SquareFactory;
import chess.piece.strategy.PieceStrategyFactory;
import chess.playCommand.PlayCommandFactory;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public abstract class PieceTest {
    protected static final SquareFactory squareFactory = new SquareFactory();
    private static final PlayCommandFactory playCommandFactory = new PlayCommandFactory();
    protected static final PieceStrategyFactory pieceStrategyFactory = new PieceStrategyFactory(playCommandFactory);
    protected static final PieceFactory pieceFactory = new PieceFactory(pieceStrategyFactory);
    protected static final PositionFactory positionFactory = new PositionFactory();
    protected static final BoardFactory boardFactory = new BoardFactory(squareFactory, pieceFactory, positionFactory);

    protected static void testPiecesEqual(PieceType pieceType) {
        assertEquals(pieceFactory.createPiece(pieceType, Color.WHITE), pieceFactory.createPiece(pieceType, Color.WHITE));
        assertNotEquals(pieceFactory.createPiece(pieceType, Color.WHITE), pieceFactory.createPiece(pieceType, Color.BLACK));
    }

    protected static void testMoves(Board board, Position position, List<Position> expectedMoves) {
        assertTrue(board.hasPiece(position));
        final Piece piece = board.getPiece(position).orElseThrow();
        final List<Position> actualMoves = piece.getValidMoves(position, board);

        assertEquals(expectedMoves.size(), actualMoves.size());
        for (Position element : expectedMoves) {
            assertTrue(actualMoves.contains(element));
        }
    }

    protected static void showBoard(Board board) {
        System.out.println(board + "\n");
    }
}
