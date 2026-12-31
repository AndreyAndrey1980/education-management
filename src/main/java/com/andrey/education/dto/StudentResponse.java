package com.andrey.education.dto;

import java.util.Set;

public class StudentResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private Set<Long> groupIds;

    public StudentResponse() {
    }

    public StudentResponse(
            Long id,
            String firstName,
            String lastName,
            String email,
            Set<Long> groupIds
    ) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.groupIds = groupIds;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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