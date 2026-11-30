package chess.piece;

import chess.Color;
import chess.position.Position;
import chess.board.Board;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class QueenTest extends PieceTest {
    @Test
    public void testEquals() {
        testPiecesEqual(PieceType.QUEEN);
    }

    @Test
    public void testEmptyMoves() {
        final Position position = positionFactory.create('C', 3);
        final Map<Position, Piece> pieces = Map.of(position, pieceFactory.createQueen(Color.WHITE));
        final Board board = boardFactory.createSizedBoardWithPieces(5, pieces);

        final List<Position> expectedMoves = new ArrayList<>();
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(1, 'A', 'C', 'E'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(2, 'B', 'C', 'D'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(3, 'A', 'B', 'D', 'E'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(4, 'B', 'C', 'D'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(5, 'A', 'C', 'E'));

        showBoard(board);
        testMoves(board, position, expectedMoves);
    }

    @Test
    public void testNonInterferingMoves() {
        final Position position = positionFactory.create('C', 3);
        final Map<Position, Piece> pieces = Map.of(
                position, pieceFactory.createQueen(Color.WHITE),
                position.offset(1, 2), pieceFactory.createQueen(Color.WHITE),
                position.offset(2, 1), pieceFactory.createQueen(Color.BLACK)
        );
        final Board board = boardFactory.createSizedBoardWithPieces(5, pieces);

        final List<Position> expectedMoves = new ArrayList<>();
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(1, 'A', 'C', 'E'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(2, 'B', 'C', 'D'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(3, 'A', 'B', 'D', 'E'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(4, 'B', 'C', 'D'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(5, 'A', 'C', 'E'));

        showBoard(board);
        testMoves(board, position, expectedMoves);
    }

    @Test
    public void testCapturingMoves() {
        final Position position = positionFactory.create('C', 3);
        final Map<Position, Piece> pieces = Map.of(
                position, pieceFactory.createQueen(Color.WHITE),
                position.offset(0, 1), pieceFactory.createQueen(Color.WHITE),
                position.offset(1, 0), pieceFactory.createQueen(Color.BLACK),
                position.offset(0, -2), pieceFactory.createQueen(Color.BLACK),
                position.offset(-2, 0), pieceFactory.createQueen(Color.WHITE),
                position.offset(1, 1), pieceFactory.createQueen(Color.WHITE),
                position.offset(1, -1), pieceFactory.createQueen(Color.BLACK),
                position.offset(-2, -2), pieceFactory.createQueen(Color.BLACK),
                position.offset(-2, 2), pieceFactory.createQueen(Color.WHITE)
        );
        final Board board = boardFactory.createSizedBoardWithPieces(5, pieces);

        final List<Position> expectedMoves = new ArrayList<>();
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(1, 'A', 'C'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(2, 'B', 'C', 'D'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(3, 'B', 'D'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(4, 'B'));

        showBoard(board);
        testMoves(board, position, expectedMoves);
    }
}
