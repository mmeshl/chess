package chess.event;

import chess.subscriber.ISubscriber;

import java.util.EnumMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public final class EventBus {
    private static final EventBus instance = new EventBus();

    private final Map<EventType, Set<ISubscriber>> subscribers = new EnumMap<>(EventType.class);

    public static EventBus getInstance() {
        return instance;
    }

    public synchronized void subscribe(EventType eventType, ISubscriber subscriber) {
        getEventSubscribers(eventType).add(subscriber);
    }

    public synchronized void subscribe(ISubscriber subscriber, EventType... eventTypes) {
        for (EventType eventType : eventTypes) {
            subscribe(eventType, subscriber);
        }
    }

    public synchronized void subscribeAll(ISubscriber subscriber) {
        for (EventType eventType : EventType.values()) {
            subscribe(eventType, subscriber);
        }
    }

    public synchronized void post(Event event) {
        for (ISubscriber subscriber : getEventSubscribers(event.getType())) {
            subscriber.notify(event);
        }
    }

    private synchronized Set<ISubscriber> getEventSubscribers(EventType eventType) {
        return subscribers.computeIfAbsent(eventType, _ -> new HashSet<>());
    }
}
