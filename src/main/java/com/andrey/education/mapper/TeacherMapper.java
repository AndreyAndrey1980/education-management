package com.andrey.education.mapper;

import com.andrey.education.dto.TeacherRequest;
import com.andrey.education.dto.TeacherResponse;
import com.andrey.education.entity.Teacher;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TeacherMapper {

    @Mapping(target = "courses", ignore = true)
    Teacher toEntity(TeacherRequest request);

    TeacherResponse toResponse(Teacher teacher);
}