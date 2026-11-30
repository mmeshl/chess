package chess.position;

public record Position(Integer col, Integer row) {
    public Position offset(Integer columnOffset, Integer rowOffset) {
        return new Position(col + columnOffset, row + rowOffset);
    }

    public Position oppositeRow(Integer columnOffset, Integer opposingEdgeRow) {
        return new Position(col + columnOffset, opposingEdgeRow - row - 1);
    }

    public Position oppositeRow(Integer opposingEdgeRow) {
        return oppositeRow(0, opposingEdgeRow);
    }
}
