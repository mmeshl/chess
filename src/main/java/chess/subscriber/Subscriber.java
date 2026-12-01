package chess.subscriber;

import chess.event.Event;
import chess.event.Event.*;

public abstract class Subscriber implements ISubscriber {
    @Override
    public void notify(Event event) {
        switch (event) {
            case BoardChanged boardChanged -> onBoardChanged(boardChanged);
            case PieceMoved pieceMoved -> onPieceMoved(pieceMoved);
            case PieceTaken pieceTaken -> onPieceTaken(pieceTaken);
            case PiecePromoted piecePromoted -> onPiecePromoted(piecePromoted);
            case LastKingStanding lastKingStanding -> onLastKingStanding(lastKingStanding);
            case GameEnded gameEnded -> onGameEnded(gameEnded);
            case PositionSelected positionSelected -> onPositionSelected(positionSelected);
            case PromotionRequested promotionRequested -> onPromotionRequested(promotionRequested);
        }
    }

    protected void onBoardChanged(BoardChanged boardChanged) {

    }

    protected void onPieceMoved(PieceMoved pieceMoved) {

    }

    protected void onPieceTaken(PieceTaken pieceTaken) {

    }

    protected void onPiecePromoted(PiecePromoted piecePromoted) {

    }

    protected void onLastKingStanding(LastKingStanding lastKingStanding) {

    }

    protected void onGameEnded(GameEnded gameEnded) {

    }

    protected void onPositionSelected(PositionSelected positionSelected) {

    }

    protected void onPromotionRequested(PromotionRequested promotionRequested) {

    }
}
