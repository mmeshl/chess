package chess.piece;

import chess.Color;
import chess.position.Position;
import chess.board.Board;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class KnightTest extends PieceTest {
    @Test
    public void testEquals() {
        testPiecesEqual(PieceType.KNIGHT);
    }

    @Test
    public void testEmptyMoves() {
        final Position position = positionFactory.create('C', 3);
        final Map<Position, Piece> pieces = Map.of(position, pieceFactory.createKnight(Color.WHITE));
        final Board board = boardFactory.createSizedBoardWithPieces(5, pieces);

        final List<Position> expectedMoves = new ArrayList<>();
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(1, 'B', 'D'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(2, 'A', 'E'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(4, 'A', 'E'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(5, 'B', 'D'));

        showBoard(board);
        testMoves(board, position, expectedMoves);
    }

    @Test
    public void testNonInterferingMoves() {
        final Position position = positionFactory.create('C', 3);
        final Map<Position, Piece> pieces = Map.of(
                position, pieceFactory.createKnight(Color.WHITE),
                position.offset(1, 0), pieceFactory.createKnight(Color.WHITE),
                position.offset(-2, 0), pieceFactory.createKnight(Color.BLACK)
        );
        final Board board = boardFactory.createSizedBoardWithPieces(5, pieces);

        final List<Position> expectedMoves = new ArrayList<>();
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(1, 'B', 'D'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(2, 'A', 'E'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(4, 'A', 'E'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(5, 'B', 'D'));

        showBoard(board);
        testMoves(board, position, expectedMoves);
    }

    @Test
    public void testCapturingMoves() {
        final Position position = positionFactory.create('C', 3);
        final Map<Position, Piece> pieces = Map.of(
                position, pieceFactory.createKnight(Color.WHITE),
                position.offset(2, 1), pieceFactory.createKnight(Color.WHITE),
                position.offset(-2, -1), pieceFactory.createKnight(Color.BLACK)
        );
        final Board board = boardFactory.createSizedBoardWithPieces(5, pieces);

        final List<Position> expectedMoves = new ArrayList<>();
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(1, 'B', 'D'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(2, 'A', 'E'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(4, 'A'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(5, 'B', 'D'));

        showBoard(board);
        testMoves(board, position, expectedMoves);
    }
}
