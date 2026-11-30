package chess.piece;

import chess.Color;
import chess.position.Position;
import chess.board.Board;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class BishopTest extends PieceTest {
    @Test
    public void testEquals() {
        testPiecesEqual(PieceType.BISHOP);
    }

    @Test
    public void testEmptyMoves() {
        final Position position = positionFactory.create('C', 3);
        final Map<Position, Piece> pieces = Map.of(position, pieceFactory.createBishop(Color.WHITE));
        final Board board = boardFactory.createSizedBoardWithPieces(5, pieces);

        final List<Position> expectedMoves = new ArrayList<>();
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(1, 'A', 'E'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(2, 'B', 'D'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(4, 'B', 'D'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(5, 'A', 'E'));

        showBoard(board);
        testMoves(board, position, expectedMoves);
    }

    @Test
    public void testNonInterferingMoves() {
        final Position position = positionFactory.create('C', 3);
        final Map<Position, Piece> pieces = Map.of(
                position, pieceFactory.createBishop(Color.WHITE),
                position.offset(1, 0), pieceFactory.createBishop(Color.WHITE),
                position.offset(-1, 0), pieceFactory.createBishop(Color.BLACK),
                position.offset(0, 1), pieceFactory.createBishop(Color.WHITE),
                position.offset(0, -1), pieceFactory.createBishop(Color.BLACK)
        );
        final Board board = boardFactory.createSizedBoardWithPieces(5, pieces);

        final List<Position> expectedMoves = new ArrayList<>();
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(1, 'A', 'E'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(2, 'B', 'D'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(4, 'B', 'D'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(5, 'A', 'E'));

        showBoard(board);
        testMoves(board, position, expectedMoves);
    }

    @Test
    public void testCapturingMoves() {
        final Position position = positionFactory.create('C', 3);
        final Map<Position, Piece> pieces = Map.of(
                position, pieceFactory.createBishop(Color.WHITE),
                position.offset(1, 1), pieceFactory.createBishop(Color.WHITE),
                position.offset(-1, -1), pieceFactory.createBishop(Color.BLACK),
                position.offset(-2, 2), pieceFactory.createBishop(Color.WHITE),
                position.offset(2, -2), pieceFactory.createBishop(Color.BLACK)
        );
        final Board board = boardFactory.createSizedBoardWithPieces(5, pieces);

        final List<Position> expectedMoves = new ArrayList<>();
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(1, 'E'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(2, 'B', 'D'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(4, 'B'));

        showBoard(board);
        testMoves(board, position, expectedMoves);
    }
}
