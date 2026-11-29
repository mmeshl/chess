package chess.piece.strategies;

import chess.Color;
import chess.Position;
import chess.board.Board;
import chess.piece.PieceName;

import java.util.stream.Stream;

public final class QueenStrategy extends PieceStrategy implements IPieceStrategy {
    public QueenStrategy() {
        super(PieceName.QUEEN);
    }

    @Override
    public String toString() {
        return "\uDB82\uDC5A";
    }

    @Override
    public Stream<Position> getValidMoves(Position position, Color color, Board board) {
        return Stream.concat(board.getHorizontalVerticalPositions(position), board.getCrossPositions(position))
                .filter(move -> !position.equals(move))
                .filter(move -> !board.piecesBetween(position, move))
                .filter(move -> !board.hasPiece(move, color));
    }
}
