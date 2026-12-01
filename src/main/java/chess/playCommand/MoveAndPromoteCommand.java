package chess.playCommand;

import chess.event.Event;
import chess.event.EventBus;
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

    public MoveAndPromoteCommand(MoveCommand moveCommand, IPieceStrategy strategy) {
        this(moveCommand.board, moveCommand.startingPosition, moveCommand.endingPosition, strategy);
    }

    @Override
    public Boolean execute() {
        super.execute();
        final Optional<Piece> piece = board.getPiece(endingPosition);
        if (piece.isEmpty()) {
            return false;
        }

        piece.get().promote(strategy);
        return true;
    }

    @Override
    public void postEvents() {
        super.postEvents();
        EventBus.getInstance().post(new Event.PiecePromoted(board.getPiece(endingPosition).orElseThrow()));
    }

    public IPieceStrategy getStrategy() {
        return strategy;
    }
}
