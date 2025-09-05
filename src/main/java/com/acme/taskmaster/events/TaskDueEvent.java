package com.acme.taskmaster.events;


public record TaskDueEvent(String taskId) implements DomainEvent {}