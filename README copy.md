# TaskMaster – Java SE Task Manager


## 📖 Project Overview
TaskMaster is a **Java SE console-based Task Manager** application designed with **Object-Oriented Design principles** and **well-established design patterns**. It allows users to create, list, complete, and export tasks. The project showcases clean architecture, separation of concerns, and optional persistence with an H2 database.


---


## ✨ Features
- Add, list, and complete tasks.
- Export tasks in **CSV**, **JSON**, and **XML** formats.
- Persistence options:
- In-memory repository (default).
- H2 JDBC repository (optional).
- Event system with observers to notify when tasks are added/completed.
- Built with extensibility and maintainability in mind.


---


## 🛠 Technologies & Patterns
- **Java SE 17** – Core language platform.
- **Maven** – Dependency management & build tool.
- **JUnit 5** – Unit testing.
- **H2 Database** – Optional persistence.
- **Design Patterns**:
- **Builder** – Task construction.
- **Repository** – Persistence abstraction.
- **Observer** – Event notifications.
- **Template Method** – Exporters.
- **Decorator (optional)** – Caching or extending repositories.

---

## ▶️ Setup & Execution


### 1. Prerequisites
- Java 17 JDK installed (`java -version`).
- Maven installed (`mvn -v`).
- VS Code with **Extension Pack for Java**.


### 2. Build
```bash
mvn clean package
```


### 3. Run
```bash
mvn exec:java
```


Or press **F5** in VS Code → choose *Launch TaskMaster*.

---
## 📊 UML Diagrams

### Class Diagram
+findAll() List~Task~
+findById(UUID) Optional~Task~
+delete(UUID) void
}


class TaskService {
-TaskRepository repository
+addTask(Task) void
+listTasks() List~Task~
+completeTask(UUID) void
}


class TaskExporter {
<<abstract>>
+export(List~Task~, String) void
#format(List~Task~) String
}


class CsvTaskExporter {
+format(List~Task~) String
}


class JsonTaskExporter {
+format(List~Task~) String
}


class XmlTaskExporter {
+format(List~Task~) String
}


class TaskObserver {
<<interface>>
+onTaskAdded(Task) void
+onTaskCompleted(Task) void
}


class EventBus {
-List<TaskObserver> observers
+register(TaskObserver) void
+notifyTaskAdded(Task) void
+notifyTaskCompleted(Task) void
}


App --> TaskService
TaskService --> TaskRepository
TaskRepository <|.. InMemoryTaskRepository
TaskRepository <|.. JdbcTaskRepository
TaskExporter <|-- CsvTaskExporter
TaskExporter <|-- JsonTaskExporter
TaskExporter <|-- XmlTaskExporter
TaskService --> EventBus
EventBus --> TaskObserver
TaskBuilder --> Task







### Architectural Diagram
```mermaid
flowchart TB
UI[Console UI / App] --> Service[TaskService]
Service --> Repo[TaskRepository]
Repo -->|InMemory or JDBC/H2| DB[(Database)]
Service --> EventBus
EventBus --> Observers[Observers (logging, notifications)]
Service --> Exporter[TaskExporter (CSV/JSON/XML)]


---


##  Known Limitations
- Only a simple CLI interface (no GUI or web API).
- Basic H2 schema; tasks don’t persist across restarts unless DB is enabled.
- No authentication/security for now.
- Exports are plain files with no styling.


---


## Future Work
- Add REST API (Spring Boot or Javalin).
- Add user authentication (Basic or JWT).
- Improve persistence with migrations.
- Add scheduling & notifications.
- Create a GUI (JavaFX or web frontend).


---

