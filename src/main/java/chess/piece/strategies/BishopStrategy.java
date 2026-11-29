package chess.piece.strategies;

import chess.Color;
import chess.Position;
import chess.board.Board;
import chess.piece.PieceName;

import java.util.stream.Stream;

public final class BishopStrategy extends PieceStrategy implements IPieceStrategy {
    public BishopStrategy() {
        super(PieceName.BISHOP);
    }

    @Override
    public String toString() {
        return "\uDB82\uDC5C";
    }

    @Override
    public Stream<Position> getValidMoves(Position position, Color color, Board board) {
        return board.getCrossPositions(position)
                .filter(move -> !move.equals(position))
                .filter(move -> !board.piecesBetween(position, move))
                .filter(move -> !board.hasPiece(move, color));
    }
}
