package chess.piece;

import chess.Color;
import chess.position.Position;
import chess.board.Board;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class KingTest extends PieceTest {
    @Test
    public void testEquals() {
        testPiecesEqual(PieceType.KING);
    }

    @Test
    public void testEmptyMoves() {
        final Position position = positionFactory.create('C', 3);
        final Map<Position, Piece> pieces = Map.of(position, pieceFactory.createKing(Color.WHITE));
        final Board board = boardFactory.createSizedBoardWithPieces(5, pieces);

        final List<Position> expectedMoves = new ArrayList<>();
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(2, 'B', 'C', 'D'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(3, 'B', 'D'));
        expectedMoves.addAll(positionFactory.createMultipleOnSameRow(4, 'B', 'C', 'D'));

        showBoard(board);
        testMoves(board, position, expectedMoves);
    }
}
