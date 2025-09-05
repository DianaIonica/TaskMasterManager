package com.acme.taskmaster.events;


import java.util.*;
import java.util.concurrent.*;
import java.util.function.Consumer;


public class AsyncEventBus implements EventBus, AutoCloseable {
private final Map<Class<?>, List<Consumer<?>>> handlers = new ConcurrentHashMap<>();
private final ExecutorService pool = Executors.newCachedThreadPool();


@Override
public <T extends DomainEvent> void publish(T event) {
List<Consumer<?>> list = handlers.getOrDefault(event.getClass(), List.of());
for (Consumer<?> raw : list) {
@SuppressWarnings("unchecked") Consumer<T> h = (Consumer<T>) raw;
pool.submit(() -> h.accept(event));
}
}


@Override
public <T extends DomainEvent> void subscribe(Class<T> type, Consumer<T> handler) {
handlers.computeIfAbsent(type, k -> new CopyOnWriteArrayList<>()).add(handler);
}


@Override
public void close() { pool.shutdownNow(); }
}