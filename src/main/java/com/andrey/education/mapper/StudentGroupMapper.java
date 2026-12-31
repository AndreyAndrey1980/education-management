package com.andrey.education.mapper;

import com.andrey.education.dto.StudentGroupRequest;
import com.andrey.education.dto.StudentGroupResponse;
import com.andrey.education.entity.Student;
import com.andrey.education.entity.StudentGroup;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface StudentGroupMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "students", ignore = true)
    StudentGroup toEntity(StudentGroupRequest request);

    @Mapping(target = "studentIds", source = "students")
    StudentGroupResponse toResponse(StudentGroup group);

    default Set<Long> mapStudentsToIds(Set<Student> students) {
        return students.stream()
                .map(Student::getId)
                .collect(Collectors.toSet());
    }
}