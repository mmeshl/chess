package chess.piece.strategy;

import chess.Color;
import chess.Position;
import chess.board.Board;
import chess.piece.PieceName;
import chess.playCommand.IPlayCommand;
import chess.playCommand.PlayCommandFactory;

import java.util.stream.Stream;

public abstract class PieceStrategy implements IPieceStrategy {
    private final PieceName pieceName;
    protected final PlayCommandFactory playCommandFactory;

    protected PieceStrategy(PieceName pieceName, PlayCommandFactory playCommandFactory) {
        this.pieceName = pieceName;
        this.playCommandFactory = playCommandFactory;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof PieceStrategy other)) {
            return false;
        }

        return this.pieceName.equals(other.pieceName);
    }

    @Override
    public Stream<IPlayCommand> getValidPlays(Position position, Color color, Board board) {
        return getValidMoves(position, color, board)
                .map(move -> playCommandFactory.createMoveCommand(board, position, move));
    }

    @Override
    public Boolean hasValidPlays(Position position, Color color, Board board) {
        return getValidPlays(position, color, board).findAny().isPresent();
    }

    @Override
    public void doMove() {
        // Do nothing by default
    }

    @Override
    public Boolean isKing() {
        return false;
    }
}
