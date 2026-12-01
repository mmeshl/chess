package chess.subscriber;

import chess.position.Position;
import chess.event.Event.*;

public final class LogSubscriber extends Subscriber {
    @Override
    protected void onBoardChanged(BoardChanged boardChanged) {
        System.out.println("\n" + boardChanged.board());
    }

    @Override
    protected void onPieceMoved(PieceMoved pieceMoved) {
        final String pieceName = pieceMoved.piece().getFullName();
        final String start = positionString(pieceMoved.start());
        final String end = positionString(pieceMoved.end());

        System.out.printf("%s moved from %s to %s%n", pieceName, start, end);
    }

    @Override
    protected void onPieceTaken(PieceTaken pieceTaken) {
        final String playerColor = pieceTaken.playerColor().name();
        final String opponentColor = pieceTaken.opponentColor().name();
        final String pieceName = pieceTaken.takenPiece().getName();

        System.out.printf("%s took %s's %s%n", playerColor, opponentColor, pieceName);
    }

    @Override
    protected void onPiecePromoted(PiecePromoted piecePromoted) {
        final String pieceColor = piecePromoted.piece().getColor().name();
        final String pieceName = piecePromoted.piece().getName();

        System.out.printf("%s promoted their piece to %s%n",  pieceColor, pieceName);
    }

    @Override
    protected void onLastKingStanding(LastKingStanding lastKingStanding) {
        if (lastKingStanding.winnerColor() == null) {
            System.out.println("Tie! No winners");
        } else {
            System.out.printf("%s won!%n", lastKingStanding.winnerColor());
        }
    }

    @Override
    protected void onGameEnded(GameEnded gameEnded) {
        System.out.println("Game ended!");
    }

    private static String positionString(Position position) {
        return String.format("%c%d", position.col() + 'A', position.row() + 1);
    }
}
