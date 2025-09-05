package com.acme.taskmaster.service;


import com.acme.taskmaster.domain.*;
import com.acme.taskmaster.events.*;
import com.acme.taskmaster.repository.TaskRepository;


import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.Predicate;
import java.util.logging.Logger;


public class TaskService implements AutoCloseable {
private static final Logger LOG = Logger.getLogger(TaskService.class.getName());
private final TaskRepository repo;
private final EventBus events;
private final ScheduledExecutorService scheduler;


public TaskService(TaskRepository repo, EventBus events, int checkIntervalSeconds) {
this.repo = repo; this.events = events; this.scheduler = Executors.newSingleThreadScheduledExecutor();
this.scheduler.scheduleAtFixedRate(this::checkDueTasks, checkIntervalSeconds, checkIntervalSeconds, TimeUnit.SECONDS);
}


public Task create(Task task) {
Task saved = repo.save(task);
events.publish(new TaskCreatedEvent(saved.getId()));
return saved;
}


public Optional<Task> findById(String id) { return repo.findById(id); }


public List<Task> listAll() { return repo.findAll(); }


public List<Task> filter(Predicate<Task> pred) {
var out = new ArrayList<Task>();
for (var t : repo.findAll()) if (pred.test(t)) out.add(t);
return out;
}


public Task markDone(String id) {
var t = repo.findById(id).orElseThrow(() -> new NoSuchElementException("Not found"));
var nb = new Task.Builder(t.getTitle()).id(t.getId()).description(t.getDescription()).createdAt(t.getCreatedAt()).dueAt(t.getDueAt()).priority(t.getPriority()).assignee(t.getAssignee().orElse(null)).status(TaskStatus.DONE);
t.getTags().forEach(nb::addTag);
Task updated = nb.build();
repo.save(updated);
return updated;
}


private void checkDueTasks() {
try {
List<Task> due = repo.findDueBefore(LocalDateTime.now());
for (Task t : due) { events.publish(new TaskDueEvent(t.getId())); }
} catch (Exception e) { LOG.warning("Error checking due tasks: " + e.getMessage()); }
}


@Override public void close() { scheduler.shutdownNow(); }
}