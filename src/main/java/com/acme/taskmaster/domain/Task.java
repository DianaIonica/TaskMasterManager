package com.acme.taskmaster.domain;


import com.acme.taskmaster.security.SecureRandomIds;
import java.time.LocalDateTime;
import java.util.*;


public final class Task {
private final String id;
private final String title;
private final String description;
private final LocalDateTime createdAt;
private final LocalDateTime dueAt; // nullable
private final TaskStatus status;
private final Priority priority;
private final Optional<User> assignee;
private final Set<String> tags;


private Task(String id, String title, String description, LocalDateTime createdAt, LocalDateTime dueAt, TaskStatus status, Priority priority, Optional<User> assignee, Set<String> tags) {
this.id = id; this.title = title; this.description = description; this.createdAt = createdAt; this.dueAt = dueAt; this.status = status; this.priority = priority; this.assignee = assignee; this.tags = Set.copyOf(tags);
}


public String getId() { return id; }
public String getTitle() { return title; }
public String getDescription() { return description; }
public LocalDateTime getCreatedAt() { return createdAt; }
public LocalDateTime getDueAt() { return dueAt; }
public TaskStatus getStatus() { return status; }
public Priority getPriority() { return priority; }
public Optional<User> getAssignee() { return assignee; }
public Set<String> getTags() { return tags; }


public static class Builder {
private String id = SecureRandomIds.newId();
private String title;
private String description = "";
private LocalDateTime createdAt = LocalDateTime.now();
private LocalDateTime dueAt = null;
private TaskStatus status = TaskStatus.TODO;
private Priority priority = Priority.MEDIUM;
private Optional<User> assignee = Optional.empty();
private final Set<String> tags = new HashSet<>();


public Builder(String title) { this.title = Objects.requireNonNull(title); }
public Builder id(String id) { this.id = id; return this; }
public Builder description(String d) { this.description = d; return this; }
public Builder createdAt(LocalDateTime t) { this.createdAt = t; return this; }
public Builder dueAt(LocalDateTime t) { this.dueAt = t; return this; }
public Builder status(TaskStatus s) { this.status = s; return this; }
public Builder priority(Priority p) { this.priority = p; return this; }
public Builder assignee(User u) { this.assignee = Optional.ofNullable(u); return this; }
public Builder addTag(String tag) { if (tag != null && !tag.isBlank()) tags.add(tag.trim()); return this; }
public Task build() { return new Task(id, title, description, createdAt, dueAt, status, priority, assignee, tags); }
}
}