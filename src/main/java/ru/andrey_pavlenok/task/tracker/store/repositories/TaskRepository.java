package ru.andrey_pavlenok.task.tracker.store.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.andrey_pavlenok.task.tracker.store.entities.TaskEntity;
import ru.andrey_pavlenok.task.tracker.store.entities.TaskStateEntity;

import java.util.Optional;

public interface TaskRepository extends JpaRepository<TaskEntity, Long> {
}
