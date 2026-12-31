package com.andrey.education.mapper;

import com.andrey.education.dto.StudentRequest;
import com.andrey.education.dto.StudentResponse;
import com.andrey.education.entity.Student;
import com.andrey.education.entity.StudentGroup;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    @Mapping(target = "groups", ignore = true)
    Student toEntity(StudentRequest request);

    @Mapping(target = "groupIds", source = "groups")
    StudentResponse toResponse(Student student);

    default Set<Long> mapGroupsToIds(Set<StudentGroup> groups) {
        return groups.stream()
                .map(StudentGroup::getId)
                .collect(Collectors.toSet());
    }
}