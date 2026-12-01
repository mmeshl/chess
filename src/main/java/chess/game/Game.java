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

        do {
            for (Color color : players.keySet()) {
                playTurn(color);
            }
        } while (multiplePlayersCanPlay() && multipleKingsPresent());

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

    private void playTurn(Color color) {
        final IPlayer player = players.get(color);
        Optional<Position> position;
        IPlayCommand playCommand;

        if (!player.canPlay(board)) {
            return;
        }

        do {
            do {
                position = player.getPiecePosition(board);
            } while (position.isEmpty());

            playCommand = player.getPlayCommand(position.get(), board);
        } while (!playCommand.execute());

        playCommand.postEvents();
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

    private Boolean multiplePlayersCanPlay() {
        final long nPlayers = players.values().stream()
                .filter(player -> player.canPlay(board))
                .count();

        return nPlayers > 1;
    }
}
