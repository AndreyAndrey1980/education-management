package com.andrey.education.controller;

import com.andrey.education.dto.PageResponse;
import com.andrey.education.dto.ScheduleRequest;
import com.andrey.education.dto.ScheduleResponse;
import com.andrey.education.service.CourseScheduleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/schedules")
public class CourseScheduleController {

    private final CourseScheduleService courseScheduleService;

    public CourseScheduleController(
            CourseScheduleService courseScheduleService
    ) {
        this.courseScheduleService = courseScheduleService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ScheduleResponse createSchedule(
            @Valid @RequestBody ScheduleRequest request
    ) {
        return courseScheduleService.createSchedule(request);
    }

    @GetMapping
    public PageResponse<ScheduleResponse> getAllSchedules(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return courseScheduleService.getAllSchedules(page, size);
    }

    @GetMapping("/{id}")
    public ScheduleResponse getScheduleById(@PathVariable Long id) {
        return courseScheduleService.getScheduleById(id);
    }

    @PutMapping("/{id}")
    public ScheduleResponse updateSchedule(
            @PathVariable Long id,
            @Valid @RequestBody ScheduleRequest request
    ) {
        return courseScheduleService.updateSchedule(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSchedule(@PathVariable Long id) {
        courseScheduleService.deleteSchedule(id);
    }

    @GetMapping("/group/{groupId}")
    public PageResponse<ScheduleResponse> getSchedulesByGroup(
            @PathVariable Long groupId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return courseScheduleService.getSchedulesByGroup(
                groupId,
                page,
                size
        );
    }

    @GetMapping("/teacher/{teacherId}")
    public PageResponse<ScheduleResponse> getSchedulesByTeacher(
            @PathVariable Long teacherId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return courseScheduleService.getSchedulesByTeacher(
                teacherId,
                page,
                size
        );
    }
}