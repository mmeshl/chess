package chess.playCommand;

import chess.piece.Piece;

import java.util.Optional;

public interface IPlayCommand {
    Boolean execute();
    Optional<Piece> getTakenPiece();
    void postEvents();
}
