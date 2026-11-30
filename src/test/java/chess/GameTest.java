package chess;

import chess.board.Board;
import chess.board.BoardFactory;
import chess.board.SquareFactory;
import chess.event.EventBus;
import chess.game.Game;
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
    private static final SquareFactory squareFactory = new SquareFactory();
    private static final PlayCommandFactory playCommandFactory = new PlayCommandFactory();
    private static final PieceStrategyFactory pieceStrategyFactory = new PieceStrategyFactory(playCommandFactory);
    private static final PieceFactory pieceFactory = new PieceFactory(pieceStrategyFactory);
    private static final PositionFactory positionFactory = new PositionFactory();
    private static final BoardFactory boardFactory = new BoardFactory(squareFactory, pieceFactory, positionFactory);
    private static final PlayerFactory playerFactory = new PlayerFactory(playCommandFactory);

    @Test
    public void testGame() {
        final Board board = boardFactory.createStandardBoard();

        final Map<Color, IPlayer> players = new EnumMap<>(Color.class);
        players.put(Color.WHITE, playerFactory.createRandom(Color.WHITE));
        players.put(Color.BLACK, playerFactory.createRandom(Color.BLACK));

        EventBus.getInstance().subscribeAll(new LogSubscriber());

        final Game game = new Game(board, players);
        game.play();
    }
}
