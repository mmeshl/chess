package chess;

import chess.board.Board;
import chess.board.BoardFactory;
import chess.game.Game;
import chess.graphical.ChessFrame;
import chess.playCommand.PlayCommandFactory;
import chess.player.IPlayer;
import chess.player.PlayerFactory;
import chess.position.PositionFactory;

import javax.swing.*;
import java.lang.reflect.InvocationTargetException;
import java.util.EnumMap;
import java.util.Map;

public final class ChessApp {
    private static final BoardFactory boardFactory = new BoardFactory();
    private static final PositionFactory positionFactory = new PositionFactory();
    private static final PlayCommandFactory playCommandFactory = new PlayCommandFactory();
    private static final PlayerFactory playerFactory = new PlayerFactory(playCommandFactory);

    static void main(String[] args) throws InterruptedException, InvocationTargetException {
        final Board board = boardFactory.createStandardBoard();
        final Map<Color, IPlayer> players = new EnumMap<>(Color.class);
        players.put(Color.WHITE, playerFactory.createGraphicalHuman(Color.WHITE));
        players.put(Color.BLACK, playerFactory.createRandom(Color.BLACK));
        final Game game = new Game(board, players);

        startUI(game);
        startEngine(game);
    }

    private static void startUI(Game game) throws InterruptedException, InvocationTargetException {
        SwingUtilities.invokeAndWait(() -> new ChessFrame(game, positionFactory).setVisible(true));
    }

    private static void startEngine(Game game) {
        Thread.ofPlatform().name("chess-engine").daemon(true).start(game::play);
    }
}

