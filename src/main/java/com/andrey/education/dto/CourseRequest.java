package com.andrey.education.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class CourseRequest {

    @NotBlank(message = "Название курса обязательно")
    @Size(max = 200, message = "Название курса не должно быть длиннее 200 символов")
    private String name;

    @NotBlank(message = "Описание курса обязательно")
    @Size(max = 2000, message = "Описание не должно быть длиннее 2000 символов")
    private String description;

    @NotNull(message = "Нужно указать преподавателя")
    @Positive(message = "id преподавателя должен быть положительным")
    private Long teacherId;

    public CourseRequest() {
    }

    public CourseRequest(String name, String description, Long teacherId) {
        this.name = name;
        this.description = description;
        this.teacherId = teacherId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Long teacherId) {
        this.teacherId = teacherId;
    }
}