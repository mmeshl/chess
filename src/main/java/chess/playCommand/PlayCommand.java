package chess.playCommand;

import chess.position.Position;
import chess.board.Board;
import chess.piece.Piece;

import java.util.Optional;

public abstract class PlayCommand implements IPlayCommand {
    protected final Board board;
    protected final Position startingPosition;
    protected final Position endingPosition;

    protected PlayCommand(Board board, Position startingPosition, Position endingPosition) {
        this.board = board;
        this.startingPosition = startingPosition;
        this.endingPosition = endingPosition;
    }

    @Override
    public Optional<Piece> getTakenPiece() {
        return Optional.empty();
    }

    @Override
    public void postEvents() {

    }
}
