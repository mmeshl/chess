package chess.event;

import chess.Color;
import chess.piece.PieceType;
import chess.position.Position;
import chess.board.Board;
import chess.piece.Piece;

public sealed interface Event {
    record BoardChanged(Board board) implements Event {}
    record PieceMoved(Piece piece, Position start, Position end) implements Event {}
    record PieceTaken(Color playerColor, Color opponentColor, Piece takenPiece) implements Event {}
    record PiecePromoted(Piece piece) implements Event {}
    record LastKingStanding(Color winnerColor) implements Event {}
    record GameEnded() implements Event {}
    record PositionSelected(Position position) implements Event {}
    record PromotionRequested(Position position, PieceType strategyType) implements Event {}

    default EventType getType() {
        return switch (this) {
            case BoardChanged _ -> EventType.BOARD_CHANGED;
            case PieceMoved _ -> EventType.PIECE_MOVED;
            case PieceTaken _ -> EventType.PIECE_TAKEN;
            case PiecePromoted _ -> EventType.PIECE_PROMOTED;
            case LastKingStanding _ -> EventType.LAST_KING_STANDING;
            case GameEnded _ -> EventType.GAME_ENDED;
            case PositionSelected _ -> EventType.POSITION_SELECTED;
            case PromotionRequested _ -> EventType.PROMOTION_REQUESTED;
        };
    }
}
