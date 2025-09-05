package com.acme.taskmaster.importexport;


import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.format.DateTimeFormatter;

import com.acme.taskmaster.domain.Task;
import com.acme.taskmaster.repository.TaskRepository;


public class CsvTaskExporter {
private final TaskRepository repo;
private static final DateTimeFormatter F = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
public CsvTaskExporter(TaskRepository repo) { this.repo = repo; }
public void export(Path path) throws IOException {
try (BufferedWriter bw = Files.newBufferedWriter(path)) {
bw.write("title,description,dueAt,priority,assignee,tags\n");
for (Task t : repo.findAll()) {
bw.write(String.format("%s,%s,%s,%s,%s,%s\n",
escape(t.getTitle()), escape(t.getDescription()), t.getDueAt()==null?"":t.getDueAt().format(F), t.getPriority().name(), t.getAssignee().map(u->u.name()).orElse(""), String.join(";", t.getTags())
));
}
}
}
private String escape(String s) { return s == null ? "" : s.replace("\n", "\\n").replace(",", "\\,"); }
}