package com.andrey.education.dto;

import java.time.LocalDateTime;

public class ScheduleResponse {

    private Long id;
    private Long groupId;
    private Long teacherId;
    private Long courseId;
    private LocalDateTime startAt;
    private LocalDateTime endAt;

    public ScheduleResponse() {
    }

    public ScheduleResponse(
            Long id,
            Long groupId,
            Long teacherId,
            Long courseId,
            LocalDateTime startAt,
            LocalDateTime endAt
    ) {
        this.id = id;
        this.groupId = groupId;
        this.teacherId = teacherId;
        this.courseId = courseId;
        this.startAt = startAt;
        this.endAt = endAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getGroupId() {
        return groupId;
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }

    public Long getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Long teacherId) {
        this.teacherId = teacherId;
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