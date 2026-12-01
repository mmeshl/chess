package chess.game;

import chess.Color;
import chess.board.Board;
import chess.player.IPlayer;

import java.util.EnumMap;
import java.util.Map;

public final class GameBuilder {
    private final Map<Color, IPlayer> players = new EnumMap<>(Color.class);
    private final Board board;

    public GameBuilder(Board board) {
        this.board = board;
    }

    public GameBuilder addPlayer(IPlayer player) {
        players.put(player.getColor(), player);
        return this;
    }

    public Game build() {
        return new Game(board, players);
    }
}
