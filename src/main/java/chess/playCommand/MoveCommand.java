package chess.playCommand;

import chess.position.Position;
import chess.board.Board;
import chess.event.Event;
import chess.event.EventBus;
import chess.piece.Piece;

import java.util.Optional;

public class MoveCommand extends PlayCommand {
    private Piece takenPiece;

    public MoveCommand(Board board, Position startingPosition, Position endingPosition) {
        super(board, startingPosition, endingPosition);
    }

    @Override
    public Boolean execute() {
        final Optional<Piece> piece = board.getPiece(startingPosition);
        if (piece.isEmpty()) {
            return false;
        }

        takenPiece = piece.get().move(startingPosition, endingPosition, board).orElse(null);
        return true;
    }

    @Override
    public Optional<Piece> getTakenPiece() {
        return Optional.ofNullable(takenPiece);
    }

    @Override
    public void postEvents() {
        final Piece movedPiece = board.getPiece(endingPosition).orElseThrow();
        EventBus.getInstance().post(new Event.PieceMoved(movedPiece, startingPosition, endingPosition));

        if (getTakenPiece().isPresent()) {
            EventBus.getInstance().post(new Event.PieceTaken(movedPiece.getColor(), takenPiece.getColor(), takenPiece));
        }
    }

    public Position getEndingPosition() {
        return endingPosition;
    }
}
