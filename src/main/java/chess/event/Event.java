package chess.event;

import chess.Color;
import chess.Position;
import chess.board.Board;
import chess.piece.Piece;

public sealed interface Event {
    record BoardChanged(Board board) implements Event {}
    record PieceMoved(Piece piece, Position start, Position end) implements Event {}
    record PieceTaken(Color playerColor, Color opponentColor, Piece takenPiece) implements Event {}

    default EventType getType() {
        return switch (this) {
            case BoardChanged _ -> EventType.BOARD_CHANGED;
            case PieceMoved _ -> EventType.PIECE_MOVED;
            case PieceTaken _ -> EventType.PIECE_TAKEN;
        };
    }
}
