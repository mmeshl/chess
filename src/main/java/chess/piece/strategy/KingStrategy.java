package chess.piece.strategy;

import chess.Color;
import chess.position.Position;
import chess.board.Board;
import chess.piece.PieceType;
import chess.playCommand.PlayCommandFactory;

import java.util.stream.Stream;

public final class KingStrategy extends PieceStrategy {
    public KingStrategy(PlayCommandFactory playCommandFactory) {
        super(PieceType.KING, playCommandFactory);
    }

    @Override
    public String toString() {
        return "\uDB82\uDC57";
    }

    @Override
    public Stream<Position> getValidMoves(Position position, Color color, Board board) {
        return getAllMoves(position)
                .filter(board::inBounds)
                .filter(move -> !board.hasPiece(move, color));
    }

    @Override
    public Boolean isKing() {
        return true;
    }

    private Stream<Position> getAllMoves(Position position) {
        return Stream.of(
                position.offset(-1, 1), position.offset(0, 1), position.offset(1, 1),
                position.offset(-1, 0), position.offset(1, 0),
                position.offset(-1, -1), position.offset(0, -1), position.offset(1, -1)
        );
    }
}
