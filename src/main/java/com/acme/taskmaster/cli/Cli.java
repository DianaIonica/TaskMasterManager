package com.acme.taskmaster.cli;

import java.nio.file.Path;

import com.acme.taskmaster.domain.Task;
import com.acme.taskmaster.importexport.CsvTaskExporter;
import com.acme.taskmaster.importexport.CsvTaskImporter;
import com.acme.taskmaster.service.TaskService;

public class Cli {

private TaskService service;
private java.util.Scanner scanner = new java.util.Scanner(System.in);
private com.acme.taskmaster.repository.TaskRepository repo; // Added repo variable
public Cli(TaskService service, com.acme.taskmaster.repository.TaskRepository repo) {
    this.service = service;
        this.repo = repo; // Initialize repo in the constructor
    }
    
    private void createTask() {
        try {
            System.out.print("Task Name: ");
            String name = scanner.nextLine().trim();
            System.out.print("Task Description: ");
            String description = scanner.nextLine().trim();
            Task.Builder b = new Task.Builder(name).description(description);
            Task t = service.create(b.build());
            System.out.println("Created: " + t.getId());
            } catch (Exception e) {
                System.out.println("Error creating task: " + e.getMessage());
            }
        }
    

    public void run() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    }
}


private void markDone() {
System.out.print("Task ID: ");
String id = scanner.nextLine().trim();
try {
Task updated = service.markDone(id);
System.out.println("Marked done: " + updated.getId());
} catch (Exception e) { System.out.println("Error: " + e.getMessage()); }
}


private void importCsv() {
System.out.print("CSV Path: ");
try {
String p = this.scanner.nextLine().trim();
var importer = new CsvTaskImporter(repo);
importer.importFile(Path.of(p));
System.out.println("Import complete");
} catch (Exception e) { System.out.println("Import error: " + e.getMessage()); }
}


private void exportCsv() {
System.out.print("CSV Path to write: ");
try {
String p = scanner.nextLine().trim();
var exporter = new CsvTaskExporter(repo);
exporter.export(Path.of(p));
System.out.println("Exported");
} catch (Exception e) { System.out.println("Export error: " + e.getMessage()); }
private void shutdown() {
    System.out.println("Shutting down...");
    service.close();
    if (eventBus instanceof AutoCloseable ac) {
        try {
            ac.close();
        } catch (Exception ignored) {
        }
    }
}

public void run() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'run'");
}
}