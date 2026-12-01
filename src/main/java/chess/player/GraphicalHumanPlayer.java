package chess.player;

import chess.Color;
import chess.board.Board;
import chess.event.Event;
import chess.piece.Piece;
import chess.piece.PieceType;
import chess.piece.strategy.IPieceStrategy;
import chess.piece.strategy.PieceStrategyFactory;
import chess.playCommand.IPlayCommand;
import chess.playCommand.PlayCommandFactory;
import chess.position.Position;
import chess.subscriber.ISubscriber;

import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Supplier;

public class GraphicalHumanPlayer extends Player implements ISubscriber {
    final Lock lock = new ReentrantLock();
    final Condition piecePositionSelected = lock.newCondition();
    final Condition movePositionSelected = lock.newCondition();
    final PieceStrategyFactory pieceStrategyFactory;
    Position piecePosition;
    Position movePosition;
    IPieceStrategy requestedStrategy;

    protected GraphicalHumanPlayer(Color color, PlayCommandFactory playCommandFactory, PieceStrategyFactory pieceStrategyFactory) {
        super(color, playCommandFactory);
        this.pieceStrategyFactory = pieceStrategyFactory;
    }

    @Override
    protected Position getPiecePosition(Board board, List<Position> possiblePiecePositions) {
        return doWithLock(() -> {
            while (piecePosition == null) {
                piecePositionSelected.awaitUninterruptibly();
            }

            if (possiblePiecePositions.contains(piecePosition)) {
                return piecePosition;
            } else {
                piecePosition = null;
                return null;
            }
        });
    }

    @Override
    protected IPlayCommand getPlayCommand(Position position, Board board, Piece piece) {
        return doWithLock(() -> {
            while (movePosition == null) {
                movePositionSelected.awaitUninterruptibly();
            }

            final Position selected = movePosition;
            final IPieceStrategy strategy = requestedStrategy;
            piecePosition = null;
            movePosition = null;
            requestedStrategy = null;

            if (piece.getValidPromotions(position, selected, board).contains(strategy)) {
                return playCommandFactory.createMoveAndPromoteCommand(board, position, selected, strategy);
            } else if (piece.getValidMoves(position, board).contains(selected)) {
                return playCommandFactory.createMoveCommand(board, position, selected);
            } else {
                return playCommandFactory.createCancelCommand();
            }
        });
    }

    @Override
    public Boolean isHuman() {
        return true;
    }

    @Override
    public void notify(Event event) {
        if (event instanceof Event.PositionSelected(Position position)) {
            updatePositions(position, null);
        } else if (event instanceof Event.PromotionRequested(Position position, PieceType pieceType)) {
            updatePositions(position, pieceStrategyFactory.createPieceStrategy(pieceType));
        }
    }

    private void updatePositions(Position position, IPieceStrategy strategy) {
        doWithLock(() -> {
            if (piecePosition == null && movePosition == null) {
                piecePosition = position;
                piecePositionSelected.signalAll();
            } else if (movePosition == null) {
                movePosition = position;
                requestedStrategy = strategy;
                movePositionSelected.signalAll();
            }
        });
    }

    private <T> T doWithLock(Supplier<T> supplier) {
        lock.lock();
        try {
            return supplier.get();
        } finally {
            lock.unlock();
        }
    }

    private void doWithLock(Runnable runnable) {
        doWithLock(() -> {
            runnable.run();
            return null;
        });
    }
}
