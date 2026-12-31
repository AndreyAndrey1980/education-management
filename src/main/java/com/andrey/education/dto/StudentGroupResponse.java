package com.andrey.education.dto;

import java.util.Set;

public class StudentGroupResponse {

    private Long id;
    private String name;
    private Set<Long> studentIds;

    public StudentGroupResponse() {
    }

    public StudentGroupResponse(
            Long id,
            String name,
            Set<Long> studentIds
    ) {
        this.id = id;
        this.name = name;
        this.studentIds = studentIds;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Long> getStudentIds() {
        return studentIds;
    }

    public void setStudentIds(Set<Long> studentIds) {
        this.studentIds = studentIds;
    }
}