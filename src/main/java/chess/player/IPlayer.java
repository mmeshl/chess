package chess.player;

import chess.Color;
import chess.position.Position;
import chess.board.Board;
import chess.playCommand.IPlayCommand;

import java.util.Optional;

public interface IPlayer {
    Optional<Position> getPiecePosition(Board board);
    IPlayCommand getPlayCommand(Position position, Board board);
    Boolean isHuman();
    Color getColor();
    Boolean canPlay(Board board);
}
