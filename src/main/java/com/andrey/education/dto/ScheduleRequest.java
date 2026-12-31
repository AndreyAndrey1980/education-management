package com.andrey.education.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public class ScheduleRequest {

    @NotNull(message = "Нужно указать группу")
    @Positive(message = "id группы должен быть положительным")
    private Long groupId;

    @NotNull(message = "Нужно указать курс")
    @Positive(message = "id курса должен быть положительным")
    private Long courseId;

    @NotNull(message = "Нужно указать дату и время начала")
    private LocalDateTime startAt;

    @NotNull(message = "Нужно указать дату и время окончания")
    private LocalDateTime endAt;

    public ScheduleRequest() {
    }

    public ScheduleRequest(
            Long groupId,
            Long courseId,
            LocalDateTime startAt,
            LocalDateTime endAt
    ) {
        this.groupId = groupId;
        this.courseId = courseId;
        this.startAt = startAt;
        this.endAt = endAt;
    }

    public Long getGroupId() {
        return groupId;
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public LocalDateTime getStartAt() {
        return startAt;
    }

    public void setStartAt(LocalDateTime startAt) {
        this.startAt = startAt;
    }

    public LocalDateTime getEndAt() {
        return endAt;
    }

    public void setEndAt(LocalDateTime endAt) {
        this.endAt = endAt;
    }
}