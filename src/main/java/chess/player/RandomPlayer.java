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
    private static final long MAX_THINKING_MILLIS = 2500;

    private final Random random = new Random();

    public RandomPlayer(Color color, PlayCommandFactory playCommandFactory) {
        super(color, playCommandFactory);
    }

    @Override
    protected Position getPiecePosition(Board board, List<Position> possiblePositions) {
        return possiblePositions.get(random.nextInt(possiblePositions.size()));
    }

    @Override
    protected IPlayCommand getPlayCommand(Position position, Board board, Piece piece) {
        try {
            Thread.sleep(random.nextLong(MAX_THINKING_MILLIS) + MIN_THINKING_MILLIS);
        } catch (InterruptedException _) {

        }

        final List<IPlayCommand> playCommands = piece.getValidPlays(position, board);
        return playCommands.get(random.nextInt(playCommands.size()));
    }
}
