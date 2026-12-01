package chess;

import chess.board.BoardFactory;
import chess.game.Game;
import chess.game.GameBuilder;
import chess.graphical.ChessFrame;
import chess.playCommand.PlayCommandFactory;
import chess.player.PlayerFactory;
import chess.position.PositionFactory;

import javax.swing.*;
import java.lang.reflect.InvocationTargetException;

public final class ChessApp {
    private static final BoardFactory boardFactory = new BoardFactory();
    private static final PositionFactory positionFactory = new PositionFactory();
    private static final PlayCommandFactory playCommandFactory = new PlayCommandFactory();
    private static final PlayerFactory playerFactory = new PlayerFactory(playCommandFactory);

    static void main(String[] args) throws InterruptedException, InvocationTargetException {
        final Game game = new GameBuilder(boardFactory.createStandardBoard())
                .addPlayer(playerFactory.createGraphicalHuman(Color.WHITE))
                .addPlayer(playerFactory.createRandom(Color.BLACK))
                .build();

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

