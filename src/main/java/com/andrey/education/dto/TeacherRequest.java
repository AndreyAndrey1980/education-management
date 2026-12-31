package com.andrey.education.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TeacherRequest {

    @NotBlank(message = "Имя преподавателя обязательно")
    @Size(max = 100, message = "Имя не должно быть длиннее 100 символов")
    private String firstName;

    @NotBlank(message = "Фамилия преподавателя обязательна")
    @Size(max = 100, message = "Фамилия не должна быть длиннее 100 символов")
    private String lastName;

    public TeacherRequest() {
    }

    public TeacherRequest(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}