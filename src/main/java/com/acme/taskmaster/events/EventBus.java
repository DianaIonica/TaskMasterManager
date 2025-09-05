package com.acme.taskmaster.events;


import java.util.function.Consumer;


public interface EventBus {
<T extends DomainEvent> void publish(T event);
<T extends DomainEvent> void subscribe(Class<T> type, Consumer<T> handler);
}