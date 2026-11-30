package chess.piece;

import chess.Color;
import chess.position.Position;
import chess.board.Board;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public final class RookTest extends PieceTest {
    @Test
    public void testEquals() {
        testPiecesEqual(PieceType.ROOK);
    }

    @Test
    public void testEmptyMoves() {
        final Position position = positionFactory.create('C', 3);
        final Map<Position, Piece> pieces = Map.of(position, pieceFactory.createRook(Color.WHITE));
        final Board board = boardFactory.createSizedBoardWithPieces(5, pieces);

        final List<Position> expectedMoves = Stream.concat(
                        positionFactory.createMultipleOnSameRow(3, 'A', 'B', 'D', 'E').stream(),
                        positionFactory.createMultipleOnSameColumn('C', 1, 2, 4, 5).stream()
                )
                .toList();

        showBoard(board);
        testMoves(board, position, expectedMoves);
    }

    @Test
    public void testNonInterferingMoves() {
        final Position position = positionFactory.create('C', 3);
        final Map<Position, Piece> pieces = Map.of(
                position, pieceFactory.createRook(Color.WHITE),
                positionFactory.create('B', 2), pieceFactory.createRook(Color.WHITE),
                positionFactory.create('D', 2), pieceFactory.createRook(Color.BLACK),
                positionFactory.create('B', 4), pieceFactory.createRook(Color.WHITE),
                positionFactory.create('D', 4), pieceFactory.createRook(Color.BLACK)
        );
        final Board board = boardFactory.createSizedBoardWithPieces(5, pieces);

        final List<Position> expectedMoves = Stream.concat(
                        positionFactory.createMultipleOnSameRow(3, 'A', 'B', 'D', 'E').stream(),
                        positionFactory.createMultipleOnSameColumn('C', 1, 2, 4, 5).stream()
                )
                .toList();

        showBoard(board);
        testMoves(board, position, expectedMoves);
    }

    @Test
    public void testCapturingMoves() {
        final Position position = positionFactory.create('C', 3);
        final Map<Position, Piece> pieces = Map.of(
                position, pieceFactory.createRook(Color.WHITE),
                positionFactory.create('A', 3), pieceFactory.createRook(Color.WHITE),
                positionFactory.create('D', 3), pieceFactory.createRook(Color.BLACK),
                positionFactory.create('C', 4), pieceFactory.createRook(Color.WHITE),
                positionFactory.create('C', 1), pieceFactory.createRook(Color.BLACK)
        );
        final Board board = boardFactory.createSizedBoardWithPieces(5, pieces);

        final List<Position> expectedMoves = Stream.concat(
                        positionFactory.createMultipleOnSameRow(3, 'B', 'D').stream(),
                        positionFactory.createMultipleOnSameColumn('C', 1, 2).stream()
                )
                .toList();

        showBoard(board);
        testMoves(board, position, expectedMoves);
    }
}
