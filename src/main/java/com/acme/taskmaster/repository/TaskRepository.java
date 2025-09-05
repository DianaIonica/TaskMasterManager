package com.acme.taskmaster.repository;


import com.acme.taskmaster.domain.Task;
import java.time.LocalDateTime;
import java.util.List;


public interface TaskRepository extends Repository<Task, String> {
List<Task> findDueBefore(LocalDateTime when);
}