package com.andrey.education.mapper;

import com.andrey.education.dto.CourseRequest;
import com.andrey.education.dto.CourseResponse;
import com.andrey.education.entity.Course;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    @Mapping(target = "teacher", ignore = true)
    Course toEntity(CourseRequest request);

    @Mapping(target = "teacherId", source = "teacher.id")
    CourseResponse toResponse(Course course);
}