package chess;

import chess.board.Board;
import chess.board.BoardFactory;
import chess.board.SquareFactory;
import chess.event.EventBus;
import chess.game.Game;
import chess.game.GameBuilder;
import chess.piece.PieceFactory;
import chess.piece.strategy.PieceStrategyFactory;
import chess.playCommand.PlayCommandFactory;
import chess.player.IPlayer;
import chess.player.PlayerFactory;
import chess.position.PositionFactory;
import chess.subscriber.LogSubscriber;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.Map;

public final class GameTest {
    private static final PlayCommandFactory playCommandFactory = new PlayCommandFactory();
    private static final BoardFactory boardFactory = new BoardFactory();
    private static final PlayerFactory playerFactory = new PlayerFactory(playCommandFactory);

    @Test
    public void testGame() {
        final Game game = new GameBuilder(boardFactory.createStandardBoard())
                .addPlayer(playerFactory.createRandom(Color.WHITE, 0, 1))
                .addPlayer(playerFactory.createRandom(Color.BLACK, 0, 1))
                .build();

        game.play();
    }
}
