package chess.playCommand;

import chess.position.Position;
import chess.board.Board;
import chess.piece.strategy.IPieceStrategy;

public final class PlayCommandFactory {
    public IPlayCommand createCancelCommand() {
        return new CancelCommand();
    }

    public IPlayCommand createMoveCommand(Board board, Position startingPosition, Position endingPosition) {
        return new MoveCommand(board, startingPosition, endingPosition);
    }

    public IPlayCommand createMoveAndPromoteCommand(MoveCommand moveCommand, IPieceStrategy strategy) {
        return new MoveAndPromoteCommand(moveCommand, strategy);
    }

    public IPlayCommand createMoveAndPromoteCommand(Board board, Position start, Position end, IPieceStrategy strategy) {
        return new MoveAndPromoteCommand(board, start, end, strategy);
    }
}
