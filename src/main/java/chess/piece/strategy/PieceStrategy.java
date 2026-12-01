package chess.piece.strategy;

import chess.Color;
import chess.playCommand.MoveAndPromoteCommand;
import chess.position.Position;
import chess.board.Board;
import chess.piece.PieceType;
import chess.playCommand.IPlayCommand;
import chess.playCommand.PlayCommandFactory;

import java.util.stream.Stream;

public abstract class PieceStrategy implements IPieceStrategy {
    private final PieceType pieceType;
    protected final PlayCommandFactory playCommandFactory;

    protected PieceStrategy(PieceType pieceType, PlayCommandFactory playCommandFactory) {
        this.pieceType = pieceType;
        this.playCommandFactory = playCommandFactory;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof PieceStrategy other)) {
            return false;
        }

        return this.pieceType.equals(other.pieceType);
    }

    @Override
    public Stream<IPieceStrategy> getValidPromotions(Position start, Position end, Color color, Board board) {
        return getValidPlays(start, color, board)
                .filter(playCommand -> playCommand instanceof MoveAndPromoteCommand)
                .map(playCommand -> (MoveAndPromoteCommand) playCommand)
                .map(MoveAndPromoteCommand::getStrategy);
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

    @Override
    public String getName() {
        return pieceType.name();
    }
}
