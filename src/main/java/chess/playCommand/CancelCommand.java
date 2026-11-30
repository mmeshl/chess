package chess.playCommand;

public final class CancelCommand extends PlayCommand {
    public CancelCommand() {
        super(null, null, null);
    }

    @Override
    public Boolean execute() {
        return false;
    }
}
