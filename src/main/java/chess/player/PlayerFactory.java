package chess.player;

import chess.Color;
import chess.playCommand.PlayCommandFactory;

public final class PlayerFactory {
    private final PlayCommandFactory playCommandFactory;

    public PlayerFactory(PlayCommandFactory playCommandFactory) {
        this.playCommandFactory = playCommandFactory;
    }

    public IPlayer createRandom(Color color) {
        return new RandomPlayer(color, playCommandFactory);
    }

    public IPlayer createRandom(Color color, long minThinkingMillis, long maxThinkingMillis) {
        return new RandomPlayer(color, playCommandFactory, minThinkingMillis, maxThinkingMillis);
    }

    public IPlayer createGraphicalHuman(Color color) {
        return new GraphicalHumanPlayer(color, playCommandFactory);
    }
}
