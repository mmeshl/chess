package chess.piece.strategies;

import chess.Color;
import chess.Position;
import chess.board.Board;
import chess.piece.PieceName;

import java.util.stream.Stream;

public final class RookStrategy extends PieceStrategy implements IPieceStrategy {
    public RookStrategy() {
        super(PieceName.ROOK);
    }

    @Override
    public String toString() {
        return "\uDB82\uDC5B";
    }

    @Override
    public Stream<Position> getValidMoves(Position position, Color color, Board board) {
        return board.getHorizontalVerticalPositions(position)
                .filter(move -> !move.equals(position))
                .filter(move -> !board.piecesBetween(position, move))
                .filter(move -> !board.hasPiece(move, color));
    }
}
