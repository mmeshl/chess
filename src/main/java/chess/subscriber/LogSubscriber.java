package chess.subscriber;

import chess.Position;
import chess.event.Event.*;

public final class LogSubscriber extends Subscriber {
    @Override
    public void onBoardChanged(BoardChanged boardChanged) {
        System.out.println(boardChanged.board() + "\n");
    }

    @Override
    public void onPieceMoved(PieceMoved pieceMoved) {
        final String pieceName = pieceMoved.piece().getFullName();
        final String start = positionString(pieceMoved.start());
        final String end = positionString(pieceMoved.end());

        System.out.printf("%s moved from %s to %s%n", pieceName, start, end);
    }

    @Override
    public void onPieceTaken(PieceTaken pieceTaken) {
        final String playerColor = pieceTaken.playerColor().name();
        final String opponentColor = pieceTaken.opponentColor().name();
        final String pieceName = pieceTaken.takenPiece().getName();

        System.out.printf("%s took %s's %s%n", playerColor, opponentColor, pieceName);
    }

    private static String positionString(Position position) {
        return String.format("%c%d", position.col() + 'A', position.row() + 1);
    }
}
