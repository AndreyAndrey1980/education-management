package com.andrey.education.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.util.Set;

public class StudentRequest {

    @NotBlank(message = "Имя студента обязательно")
    @Size(max = 50, message = "Имя не должно быть длиннее 50 символов")
    private String firstName;

    @NotBlank(message = "Фамилия студента обязательна")
    @Size(max = 50, message = "Фамилия не должна быть длиннее 50 символов")
    private String lastName;

    @NotBlank(message = "Email обязателен")
    @Email(message = "Укажи корректный email")
    @Size(max = 100, message = "Email не должен быть длиннее 100 символов")
    private String email;

    @NotEmpty(message = "У студента должна быть хотя бы одна группа")
    private Set<@NotNull @Positive Long> groupIds;

    public StudentRequest() {
    }

    public StudentRequest(
            String firstName,
            String lastName,
            String email,
            Set<Long> groupIds
    ) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.groupIds = groupIds;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Set<Long> getGroupIds() {
        return groupIds;
    }

    public void setGroupIds(Set<Long> groupIds) {
        this.groupIds = groupIds;
    }
}