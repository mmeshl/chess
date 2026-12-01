package chess.piece;

import chess.Color;
import chess.position.Position;
import chess.board.Board;
import chess.piece.strategy.IPieceStrategy;
import chess.playCommand.IPlayCommand;

import java.util.List;
import java.util.Optional;

public final class Piece {
    private final Color color;
    private IPieceStrategy strategy;

    public Piece(Color color, IPieceStrategy strategy) {
        this.color = color;
        this.strategy = strategy;
    }

    @Override
    public String toString() {
        return String.format("%s%s", color.foreground(), strategy);
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Piece other)) {
            return false;
        }

        return this.color.equals(other.color) && this.strategy.equals(other.strategy);
    }

    public Color getColor() {
        return color;
    }

    public String getGlyph() {
        return strategy.toString();
    }

    public String getFullName() {
        return String.format("%s %s", color.name(), strategy.getName());
    }

    public String getName() {
        return strategy.getName();
    }

    public List<Position> getValidMoves(Position position, Board board) {
        return strategy.getValidMoves(position, color, board).toList();
    }

    public List<IPieceStrategy> getValidPromotions(Position start, Position end, Board board) {
        return strategy.getValidPromotions(start, end, color, board).toList();
    }

    public List<IPlayCommand> getValidPlays(Position position, Board board) {
        return strategy.getValidPlays(position, color, board).toList();
    }

    public Boolean hasValidPlays(Position position, Board board) {
        return strategy.hasValidPlays(position, color, board);
    }

    public Optional<Piece> move(Position currentPosition, Position nextPosition, Board board) {
        assert getValidMoves(currentPosition, board).contains(nextPosition);

        strategy.doMove();
        return board.movePiece(currentPosition, nextPosition);
    }

    public void promote(IPieceStrategy strategy) {
        this.strategy = strategy;
    }

    public Boolean isKing() {
        return strategy.isKing();
    }
}
