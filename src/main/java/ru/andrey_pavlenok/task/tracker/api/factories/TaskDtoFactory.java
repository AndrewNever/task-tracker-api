package ru.andrey_pavlenok.task.tracker.api.factories;

import org.springframework.stereotype.Component;
import ru.andrey_pavlenok.task.tracker.api.dto.TaskDto;
import ru.andrey_pavlenok.task.tracker.store.entities.TaskEntity;

@Component
public class TaskDtoFactory {

    public TaskDto makeTaskDto(TaskEntity entity) {

        return TaskDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}
