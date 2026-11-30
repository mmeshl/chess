package chess.piece;

import chess.Color;
import chess.piece.strategy.IPieceStrategy;
import chess.piece.strategy.PieceStrategyFactory;

public final class PieceFactory {
    private final PieceStrategyFactory pieceStrategyFactory;

    public PieceFactory(PieceStrategyFactory pieceStrategyFactory) {
        this.pieceStrategyFactory = pieceStrategyFactory;
    }

    public Piece createPiece(PieceType pieceType, Color color) {
        return switch (pieceType) {
            case PAWN -> createPawn(color);
            case ROOK -> createRook(color);
            case KNIGHT -> createKnight(color);
            case BISHOP -> createBishop(color);
            case QUEEN -> createQueen(color);
            case KING -> createKing(color);
        };
    }

    public Piece createPawn(Color color) {
        return createPiece(color, pieceStrategyFactory.createPawnStrategy());
    }

    public Piece createRook(Color color) {
        return createPiece(color, pieceStrategyFactory.createRookStrategy());
    }

    public Piece createKnight(Color color) {
        return createPiece(color, pieceStrategyFactory.createKnightStrategy());
    }

    public Piece createBishop(Color color) {
        return createPiece(color, pieceStrategyFactory.createBishopStrategy());
    }

    public Piece createQueen(Color color) {
        return createPiece(color, pieceStrategyFactory.createQueenStrategy());
    }

    public Piece createKing(Color color) {
        return createPiece(color, pieceStrategyFactory.createKingStrategy());
    }

    private Piece createPiece(Color color, IPieceStrategy pieceStrategy) {
        return new Piece(color, pieceStrategy);
    }
}
