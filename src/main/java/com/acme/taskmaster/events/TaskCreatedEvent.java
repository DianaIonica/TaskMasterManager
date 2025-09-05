package com.acme.taskmaster.events;


public record TaskCreatedEvent(String taskId) implements DomainEvent {}