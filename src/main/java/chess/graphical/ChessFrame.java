package chess.graphical;

import chess.game.Game;
import chess.position.PositionFactory;

import javax.swing.*;

public final class ChessFrame extends JFrame {
    public ChessFrame(Game game, PositionFactory positionFactory) {
        super("Chess");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(640, 640);
        add(new BoardPanel(game, positionFactory));
        setLocationRelativeTo(null);
    }
}
