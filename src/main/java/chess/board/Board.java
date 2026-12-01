package chess.board;

import chess.Color;
import chess.event.Event;
import chess.event.EventBus;
import chess.position.Position;
import chess.position.PositionFactory;
import chess.piece.Piece;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Stream;

public final class Board {
    private final List<List<Square>> squares;
    private final PositionFactory positionFactory;

    public Board(List<List<Square>> squares, PositionFactory positionFactory) {
        assert allRowsAreSameSize(squares);
        this.squares = squares;
        this.positionFactory = positionFactory;
    }

    @Override
    public String toString() {
        return String.join("\n",
                squares.reversed().stream()
                        .map(row -> String.join("", row.stream().map(Square::toString).toList()))
                        .toList());
    }

    public Optional<Piece> placePiece(Position position, Piece piece) {
        return getSquare(position).placePiece(piece);
    }

    public Boolean hasPiece(Position position) {
        return inBounds(position) && getSquare(position).hasPiece();
    }

    public Boolean hasPiece(Position position, Color color) {
        return inBounds(position) && getSquare(position).hasPiece(color);
    }

    public Boolean inBounds(Position position) {
        return inRowBounds(position) && inColumnBounds(position);
    }

    public List<List<Square>> getSquares() {
        return List.copyOf(squares);
    }

    public Optional<Piece> getPiece(Position position) {
        return getSquare(position).getPiece();
    }

    public Optional<Piece> movePiece(Position currentPosition, Position nextPosition) {
        final Optional<Piece> removedPiece = placePiece(nextPosition, removePiece(currentPosition));
        EventBus.getInstance().post(new Event.BoardChanged(this));
        return removedPiece;
    }

    public Integer getWidth() {
        return squares.getFirst().size();
    }

    public Integer getHeight() {
        return squares.size();
    }

    public Boolean piecesBetween(Position start, Position end) {
        return positionFactory.createExclusiveRange(start, end).stream()
                .anyMatch(pos -> getSquare(pos).hasPiece());
    }

    public Stream<Position> getHorizontalVerticalPositions(Position center) {
        List<Position> horizontalPositions = positionFactory
                .createExclusiveRange(center.offset(-getWidth(), 0), center.offset(getWidth(), 0));
        List<Position> verticalPositions = positionFactory
                .createExclusiveRange(center.offset(0, -getHeight()), center.offset(0, getHeight()));

        return Stream.concat(horizontalPositions.stream(), verticalPositions.stream()).filter(this::inBounds);
    }

    public Stream<Position> getCrossPositions(Position center) {
        List<Position> positions1 = positionFactory
                .createExclusiveRange(center.offset(-getWidth(), -getHeight()), center.offset(getWidth(), getHeight()));
        List<Position> positions2 = positionFactory
                .createExclusiveRange(center.offset(-getWidth(), getHeight()), center.offset(getWidth(), -getHeight()));

        return Stream.concat(positions1.stream(), positions2.stream()).filter(this::inBounds);
    }

    public List<Position> getPiecePositions(Color color) {
        final List<Position> piecePositions = new ArrayList<>();

        forEachPosition(position -> {
            if (hasPiece(position, color)) {
                piecePositions.add(position);
            }
        });

        return piecePositions;
    }

    public List<Piece> getPieces() {
        return getPiecePositions(null).stream()
                .map(position -> getPiece(position).orElseThrow())
                .toList();
    }

    public List<Piece> getPieces(Color color) {
        return getPieces().stream()
                .filter(piece -> piece.getColor().equals(color))
                .toList();
    }

    public Square getSquare(Position position) {
        assert inBounds(position);
        return getRow(position).get(position.col());
    }

    public void forEachPosition(Consumer<Position> action) {
        Position position = positionFactory.getBase();
        while (inRowBounds(position)) {
            while (inColumnBounds(position)) {
                action.accept(position);
                position = position.offset(1, 0);
            }
            position = position.offset(-getWidth(), 1);
        }
    }

    private static Boolean allRowsAreSameSize(List<List<Square>> squares) {
        int rowSize = squares.getFirst().size();
        for (List<Square> row : squares) {
            if (row.size() != rowSize) {
                return false;
            }
        }
        return true;
    }

    private Boolean inRowBounds(Position position) {
        return position.row() >= 0 && position.row() < getHeight();
    }

    private Boolean inColumnBounds(Position position) {
        return position.col() >= 0 && position.col() < getWidth();
    }

    private List<Square> getRow(Position position) {
        return squares.get(position.row());
    }

    private Piece removePiece(Position position) {
        return getSquare(position).removePiece();
    }
}
