package com.acme.taskmaster.repository.impl;


import com.acme.taskmaster.domain.Task;
import com.acme.taskmaster.repository.TaskRepository;


import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;


public class InMemoryTaskRepository implements TaskRepository {
private final Map<String, Task> map = new ConcurrentHashMap<>();


@Override public Optional<Task> findById(String id) { return Optional.ofNullable(map.get(id)); }
@Override public List<Task> findAll() { return List.copyOf(map.values()); }
@Override public Task save(Task t) { map.put(t.getId(), t); return t; }


@Override public List<Task> findDueBefore(LocalDateTime when) {
List<Task> out = new ArrayList<>();
for (Task t : map.values()) {
var due = t.getDueAt();
if (due != null && !due.isAfter(when) && t.getStatus() != com.acme.taskmaster.domain.TaskStatus.DONE) out.add(t);
}
return out;
}
}