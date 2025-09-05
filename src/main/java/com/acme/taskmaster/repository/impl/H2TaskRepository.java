package com.acme.taskmaster.repository.impl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.acme.taskmaster.domain.Priority;
import com.acme.taskmaster.domain.Task;
import com.acme.taskmaster.domain.TaskStatus;
import com.acme.taskmaster.domain.User;
import com.acme.taskmaster.repository.TaskRepository;

public class H2TaskRepository implements TaskRepository {

private final String url;
private final String user;
private final String pass;

public H2TaskRepository(String url, String user, String pass) {
    this.url = url;
    this.user = user;
    this.pass = pass;
}

@Override public Task save(Task t) {
try (Connection c = DriverManager.getConnection(url, user, pass)) {
PreparedStatement ps = c.prepareStatement("MERGE INTO tasks (id, title, description, created_at, due_at, status, priority, assignee, tags) KEY(id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)");
ps.setString(1, t.getId());
ps.setString(2, t.getTitle());
ps.setString(3, t.getDescription());
ps.setLong(4, t.getCreatedAt().toEpochSecond(ZoneOffset.UTC));
ps.setObject(5, t.getDueAt() == null ? null : t.getDueAt().toEpochSecond(ZoneOffset.UTC));
ps.setString(6, t.getStatus().name());
ps.setString(7, t.getPriority().name());
ps.setString(8, t.getAssignee().map(User::name).orElse(null));
ps.setString(9, String.join(",", t.getTags()));
ps.executeUpdate();
return t;
} catch (SQLException e) { throw new RuntimeException(e); }
}


@Override public List<Task> findDueBefore(LocalDateTime when) {
try (Connection c = DriverManager.getConnection(url, user, pass)) {
PreparedStatement ps = c.prepareStatement("SELECT * FROM tasks WHERE due_at IS NOT NULL AND due_at <= ? AND status <> ?");
ps.setLong(1, when.toEpochSecond(ZoneOffset.UTC));
ps.setString(2, TaskStatus.DONE.name());
ResultSet rs = ps.executeQuery();
List<Task> out = new ArrayList<>();
while (rs.next()) out.add(mapRow(rs));
return out;
} catch (SQLException e) { throw new RuntimeException(e); }
}


private Task mapRow(ResultSet rs) throws SQLException {
String id = rs.getString("id");
String title = rs.getString("title");
String desc = rs.getString("description");
long created = rs.getLong("created_at");
Long due = rs.getObject("due_at", Long.class);
TaskStatus status = TaskStatus.valueOf(rs.getString("status"));
Priority priority = Priority.valueOf(rs.getString("priority"));
String assigneeName = rs.getString("assignee");
String tagsCsv = rs.getString("tags");
var b = new Task.Builder(title).id(id).description(desc).createdAt(LocalDateTime.ofEpochSecond(created, 0, ZoneOffset.UTC)).status(status).priority(priority);
if (due != null) b.dueAt(LocalDateTime.ofEpochSecond(due, 0, ZoneOffset.UTC));
if (assigneeName != null) b.assignee(new User("n/a", assigneeName));
if (tagsCsv != null && !tagsCsv.isBlank()) {
for (var t : tagsCsv.split(",")) b.addTag(t);
}
return b.build();
}


@Override
public Optional<Task> findById(String id) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'findById'");
}


@Override
public List<Task> findAll() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'findAll'");
}
}