package chess;

import chess.board.BoardFactory;
import chess.event.EventBus;
import chess.game.Game;
import chess.game.GameBuilder;
import chess.piece.strategy.PieceStrategyFactory;
import chess.playCommand.PlayCommandFactory;
import chess.player.PlayerFactory;
import chess.subscriber.LogSubscriber;
import org.junit.jupiter.api.Test;

public final class GameTest {
    private static final PlayCommandFactory playCommandFactory = new PlayCommandFactory();
    private static final PieceStrategyFactory pieceStrategyFactory = new PieceStrategyFactory(playCommandFactory);
    private static final BoardFactory boardFactory = new BoardFactory();
    private static final PlayerFactory playerFactory = new PlayerFactory(playCommandFactory, pieceStrategyFactory);

    @Test
    public void testGame() {
        EventBus.getInstance().subscribeAll(new LogSubscriber());

        final Game game = new GameBuilder(boardFactory.createStandardBoard())
                .addPlayer(playerFactory.createRandom(Color.WHITE, 0, 1))
                .addPlayer(playerFactory.createRandom(Color.BLACK, 0, 1))
                .build();

        game.play();
    }
}
