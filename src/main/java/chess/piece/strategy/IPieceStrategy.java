package chess.piece.strategy;

import chess.Color;
import chess.position.Position;
import chess.board.Board;
import chess.playCommand.IPlayCommand;

import java.util.stream.Stream;

public interface IPieceStrategy {
    Stream<Position> getValidMoves(Position position, Color color, Board board);
    Stream<IPieceStrategy> getValidPromotions(Position start, Position end, Color color, Board board);
    Stream<IPlayCommand> getValidPlays(Position position, Color color, Board board);
    Boolean hasValidPlays(Position position, Color color, Board board);
    void doMove();
    Boolean isKing();
    String getName();
}
