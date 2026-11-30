package chess.subscriber;

import chess.event.Event;

public interface ISubscriber {
    void notify(Event event);
}
