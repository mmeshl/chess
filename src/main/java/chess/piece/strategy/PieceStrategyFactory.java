package chess.piece.strategy;

import chess.playCommand.PlayCommandFactory;

public final class PieceStrategyFactory {
    private final PlayCommandFactory playCommandFactory;

    public PieceStrategyFactory(PlayCommandFactory playCommandFactory) {
        this.playCommandFactory = playCommandFactory;
    }

    public IPieceStrategy createPawnStrategy() {
        return new PawnStrategy(playCommandFactory);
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
}
