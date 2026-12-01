package chess.piece.strategy;

import chess.piece.PieceType;
import chess.playCommand.PlayCommandFactory;

import java.util.List;

public final class PieceStrategyFactory {
    private final PlayCommandFactory playCommandFactory;

    public PieceStrategyFactory(PlayCommandFactory playCommandFactory) {
        this.playCommandFactory = playCommandFactory;
    }

    public IPieceStrategy createPawnStrategy() {
        return new PawnStrategy(playCommandFactory, this);
    }

    public IPieceStrategy createRookStrategy() {
        return new RookStrategy(playCommandFactory);
    }

    public IPieceStrategy createKnightStrategy() {
        return new KnightStrategy(playCommandFactory);
    }

    public IPieceStrategy createBishopStrategy() {
        return new BishopStrategy(playCommandFactory);
    }

    public IPieceStrategy createQueenStrategy() {
        return new QueenStrategy(playCommandFactory);
    }

    public IPieceStrategy createKingStrategy() {
        return new KingStrategy(playCommandFactory);
    }

    public List<IPieceStrategy> createPromotable() {
        return List.of(createRookStrategy(), createKnightStrategy(), createBishopStrategy(), createQueenStrategy());
    }

    public IPieceStrategy createPieceStrategy(PieceType pieceType) {
        return switch (pieceType) {
            case PAWN -> createPawnStrategy();
            case ROOK -> createRookStrategy();
            case KNIGHT -> createKnightStrategy();
            case BISHOP -> createBishopStrategy();
            case QUEEN -> createQueenStrategy();
            case KING -> createKingStrategy();
        };
    }
}
