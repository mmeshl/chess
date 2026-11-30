package chess.piece.strategy;

import chess.Color;
import chess.position.Position;
import chess.board.Board;
import chess.piece.PieceType;
import chess.playCommand.PlayCommandFactory;

import java.util.stream.Stream;

public final class RookStrategy extends PieceStrategy {
    public RookStrategy(PlayCommandFactory playCommandFactory) {
        super(PieceType.ROOK, playCommandFactory);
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
