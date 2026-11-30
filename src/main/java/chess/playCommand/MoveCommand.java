package chess.playCommand;

import chess.Position;
import chess.board.Board;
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
}
