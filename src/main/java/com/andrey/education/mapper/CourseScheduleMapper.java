package com.andrey.education.mapper;

import com.andrey.education.dto.ScheduleRequest;
import com.andrey.education.dto.ScheduleResponse;
import com.andrey.education.entity.CourseSchedule;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CourseScheduleMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "group", ignore = true)
    @Mapping(target = "teacher", ignore = true)
    @Mapping(target = "course", ignore = true)
    CourseSchedule toEntity(ScheduleRequest request);

    @Mapping(target = "groupId", source = "group.id")
    @Mapping(target = "teacherId", source = "teacher.id")
    @Mapping(target = "courseId", source = "course.id")
    ScheduleResponse toResponse(CourseSchedule schedule);
}