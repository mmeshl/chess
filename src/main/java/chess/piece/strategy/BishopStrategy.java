package chess.piece.strategy;

import chess.Color;
import chess.Position;
import chess.board.Board;
import chess.piece.PieceName;
import chess.playCommand.PlayCommandFactory;

import java.util.stream.Stream;

public final class BishopStrategy extends PieceStrategy {
    public BishopStrategy(PlayCommandFactory playCommandFactory) {
        super(PieceName.BISHOP, playCommandFactory);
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
