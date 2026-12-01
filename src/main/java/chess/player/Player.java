package chess.player;

import chess.Color;
import chess.position.Position;
import chess.board.Board;
import chess.piece.Piece;
import chess.playCommand.IPlayCommand;
import chess.playCommand.PlayCommandFactory;

import java.util.List;
import java.util.Optional;

public abstract class Player implements IPlayer {
    protected final Color color;
    protected final PlayCommandFactory playCommandFactory;

    protected Player(Color color, PlayCommandFactory playCommandFactory) {
        this.color = color;
        this.playCommandFactory = playCommandFactory;
    }

    @Override
    public Optional<Position> getPiecePosition(Board board) {
        return Optional.ofNullable(getPiecePosition(board, board.getPiecePositions(color)));
    }

    @Override
    public IPlayCommand getPlayCommand(Position position, Board board) {
        final Optional<Piece> piece = board.getPiece(position);
        if (piece.isPresent() && piece.get().hasValidPlays(position, board)) {
            return getPlayCommand(position, board, piece.get());
        } else {
            return playCommandFactory.createCancelCommand();
        }
    }

    @Override
    public Boolean isHuman() {
        return false;
    }

    @Override
    public Color getColor() {
        return color;
    }

    @Override
    public Boolean canPlay(Board board) {
        return !board.getPiecePositions(color).isEmpty() && kingPresent(board);
    }

    protected abstract Position getPiecePosition(Board board, List<Position> possiblePiecePositions);
    protected abstract IPlayCommand getPlayCommand(Position position, Board board, Piece piece);

    private Boolean kingPresent(Board board) {
        return board.getPieces(color).stream().anyMatch(Piece::isKing);
    }
}
