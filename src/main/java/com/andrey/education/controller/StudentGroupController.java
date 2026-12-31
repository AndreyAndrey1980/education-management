package com.andrey.education.controller;

import com.andrey.education.dto.PageResponse;
import com.andrey.education.dto.StudentGroupRequest;
import com.andrey.education.dto.StudentGroupResponse;
import com.andrey.education.service.StudentGroupService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/groups")
public class StudentGroupController {

    private final StudentGroupService studentGroupService;

    public StudentGroupController(StudentGroupService studentGroupService) {
        this.studentGroupService = studentGroupService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentGroupResponse createGroup(
            @Valid @RequestBody StudentGroupRequest request
    ) {
        return studentGroupService.createGroup(request);
    }

    @GetMapping
    public PageResponse<StudentGroupResponse> getAllGroups(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return studentGroupService.getAllGroups(page, size);
    }

    @GetMapping("/{id}")
    public StudentGroupResponse getGroupById(@PathVariable Long id) {
        return studentGroupService.getGroupById(id);
    }

    @PutMapping("/{id}")
    public StudentGroupResponse updateGroup(
            @PathVariable Long id,
            @Valid @RequestBody StudentGroupRequest request
    ) {
        return studentGroupService.updateGroup(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGroup(@PathVariable Long id) {
        studentGroupService.deleteGroup(id);
    }
}