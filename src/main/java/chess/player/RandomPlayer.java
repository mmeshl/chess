package chess.player;

import chess.Color;
import chess.position.Position;
import chess.board.Board;
import chess.piece.Piece;
import chess.playCommand.IPlayCommand;
import chess.playCommand.PlayCommandFactory;

import java.util.List;
import java.util.Random;

public final class RandomPlayer extends Player {
    private static final long MIN_THINKING_MILLIS = 500;
    private static final long MAX_THINKING_MILLIS = 2000;

    private final Random random = new Random();
    private final long minThinkingMillis;
    private final long maxThinkingMillis;

    public RandomPlayer(Color color, PlayCommandFactory playCommandFactory, long minThinkingMillis, long maxThinkingMillis) {
        this.minThinkingMillis = minThinkingMillis;
        this.maxThinkingMillis = maxThinkingMillis;
        super(color, playCommandFactory);
    }

    public RandomPlayer(Color color, PlayCommandFactory playCommandFactory) {
        this(color, playCommandFactory, MIN_THINKING_MILLIS, MAX_THINKING_MILLIS);
    }

    @Override
    protected Position getPiecePosition(Board board, List<Position> possiblePositions) {
        return possiblePositions.get(random.nextInt(possiblePositions.size()));
    }

    @Override
    protected IPlayCommand getPlayCommand(Position position, Board board, Piece piece) {
        think();
        final List<IPlayCommand> playCommands = piece.getValidPlays(position, board);
        return playCommands.get(random.nextInt(playCommands.size()));
    }

    private void think() {
        if (maxThinkingMillis <= 0) {
            return;
        }

        try {
            Thread.sleep(random.nextLong(maxThinkingMillis) + minThinkingMillis);
        } catch (InterruptedException _) {

        }
    }
}
