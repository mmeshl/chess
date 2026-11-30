package chess.playCommand;

import chess.position.Position;
import chess.board.Board;
import chess.piece.Piece;
import chess.piece.strategy.IPieceStrategy;

import java.util.Optional;

public final class MoveAndPromoteCommand extends MoveCommand {
    private final IPieceStrategy strategy;

    public MoveAndPromoteCommand(Board board, Position startingPosition, Position endingPosition, IPieceStrategy strategy) {
        super(board, startingPosition, endingPosition);
        this.strategy = strategy;
    }

    @Override
    public Boolean execute() {
        final Optional<Piece> piece = board.getPiece(startingPosition);
        if (piece.isEmpty()) {
            return false;
        }

        piece.get().promote(strategy);
        return true;
    }
}
