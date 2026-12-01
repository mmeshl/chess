package chess.player;

import chess.Color;
import chess.piece.strategy.PieceStrategyFactory;
import chess.playCommand.PlayCommandFactory;

public final class PlayerFactory {
    private final PlayCommandFactory playCommandFactory;
    private final PieceStrategyFactory pieceStrategyFactory;

    public PlayerFactory(PlayCommandFactory playCommandFactory, PieceStrategyFactory pieceStrategyFactory) {
        this.playCommandFactory = playCommandFactory;
        this.pieceStrategyFactory = pieceStrategyFactory;
    }

    public IPlayer createRandom(Color color) {
        return new RandomPlayer(color, playCommandFactory);
    }

    public IPlayer createRandom(Color color, long minThinkingMillis, long maxThinkingMillis) {
        return new RandomPlayer(color, playCommandFactory, minThinkingMillis, maxThinkingMillis);
    }

    public IPlayer createGraphicalHuman(Color color) {
        return new GraphicalHumanPlayer(color, playCommandFactory, pieceStrategyFactory);
    }
}
