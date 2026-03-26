package ru.andrey_pavlenok.task.tracker.api.factories;

import org.springframework.stereotype.Component;
import ru.andrey_pavlenok.task.tracker.api.dto.ProjectDto;
import ru.andrey_pavlenok.task.tracker.store.entities.ProjectEntity;

@Component
public class ProjectDtoFactory {

    public ProjectDto makeProjectDto(ProjectEntity entity) {

        return ProjectDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
