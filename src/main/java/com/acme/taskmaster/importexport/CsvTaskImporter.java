package com.acme.taskmaster.importexport;


import com.acme.taskmaster.domain.*;
import com.acme.taskmaster.repository.TaskRepository;


import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class CsvTaskImporter extends AbstractImporter<Task> {
private final TaskRepository repo;
private static final DateTimeFormatter F = DateTimeFormatter.ISO_LOCAL_DATE_TIME;


public CsvTaskImporter(TaskRepository repo) { this.repo = repo; }


@Override protected void parse(Reader reader) throws IOException {
try (BufferedReader br = new BufferedReader(reader)) {
String line = br.readLine(); // skip header
while ((line = br.readLine()) != null) {
String[] t = line.split(",");
// expected CSV: title,description,dueAt(ISO),priority,assignee,tags
var b = new Task.Builder(t[0]).description(t.length>1 ? t[1] : "");
if (t.length>2 && !t[2].isBlank()) b.dueAt(LocalDateTime.parse(t[2], F));
if (t.length>3 && !t[3].isBlank()) b.priority(Priority.valueOf(t[3]));
if (t.length>4 && !t[4].isBlank()) b.assignee(new User("n/a", t[4]));
if (t.length>5 && !t[5].isBlank()) for (var tag : t[5].split(";")) b.addTag(tag);
repo.save(b.build());
}
}
}
}