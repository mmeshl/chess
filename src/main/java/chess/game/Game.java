package chess.game;

import chess.Color;
import chess.board.Board;
import chess.event.Event;
import chess.event.EventBus;
import chess.piece.Piece;
import chess.playCommand.IPlayCommand;
import chess.player.IPlayer;
import chess.position.Position;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class Game {
    private final Board board;
    private final Map<Color, IPlayer> players;

    public Game(Board board, Map<Color, IPlayer> players) {
        assert allPlayersPresent(players);
        this.board = board;
        this.players = players;
    }

    public Board getBoard() {
        return board;
    }

    public List<IPlayer> getHumanPlayers() {
        return players.values().stream().filter(IPlayer::isHuman).toList();
    }

    public void play() {
        final Map<Color, Boolean> playedPreviousTurn = new EnumMap<>(Color.class);

        do {
            for (Color color : players.keySet()) {
                final Boolean playedTurn = playTurn(color);
                playedPreviousTurn.put(color, playedTurn);
                if (!playedTurn || !multipleKingsPresent()) {
                    break;
                }
            }
        } while (playedPreviousTurn.values().stream().allMatch(Boolean::booleanValue) && multipleKingsPresent());

        EventBus.getInstance().post(new Event.LastKingStanding(getWinnerColor()));
        EventBus.getInstance().post(new Event.GameEnded());
    }

    private static Boolean allPlayersPresent(Map<Color, IPlayer> players) {
        for (Color color : Color.values()) {
            if (players.getOrDefault(color, null) == null) {
                return false;
            }
        }
        return true;
    }

    private Boolean playTurn(Color color) {
        final IPlayer player = players.get(color);
        Optional<Position> position;
        IPlayCommand playCommand;

        do {
            position = player.getPiecePosition(board);
            if (position.isEmpty()) {
                return false; // No positions are available so the player cannot play
            }
            playCommand = player.getPlayCommand(position.get(), board);
        } while (!playCommand.execute());

        playCommand.postEvents();
        return true;
    }

    private Boolean multipleKingsPresent() {
        final long nKings = board.getPiecePositions().stream()
                .map(pos -> board.getPiece(pos).orElseThrow())
                .filter(Piece::isKing)
                .count();

        return nKings > 1;
    }

    private Color getWinnerColor() {
        if (multipleKingsPresent()) {
            return null;
        } else {
            return board.getPiecePositions().stream()
                    .map(pos -> board.getPiece(pos).orElseThrow())
                    .filter(Piece::isKing)
                    .map(Piece::getColor)
                    .findAny()
                    .orElseThrow();
        }
    }
}
