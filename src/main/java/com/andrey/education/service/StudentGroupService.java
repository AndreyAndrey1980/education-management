package com.andrey.education.service;

import com.andrey.education.dto.PageResponse;
import com.andrey.education.dto.StudentGroupRequest;
import com.andrey.education.dto.StudentGroupResponse;
import com.andrey.education.entity.Student;
import com.andrey.education.entity.StudentGroup;
import com.andrey.education.mapper.StudentGroupMapper;
import com.andrey.education.repository.StudentGroupRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashSet;

@Service
@Transactional
public class StudentGroupService {

    private final StudentGroupRepository studentGroupRepository;
    private final StudentGroupMapper studentGroupMapper;

    public StudentGroupService(
            StudentGroupRepository studentGroupRepository,
            StudentGroupMapper studentGroupMapper
    ) {
        this.studentGroupRepository = studentGroupRepository;
        this.studentGroupMapper = studentGroupMapper;
    }

    public StudentGroupResponse createGroup(StudentGroupRequest request) {
        StudentGroup group = studentGroupMapper.toEntity(request);
        StudentGroup savedGroup = studentGroupRepository.save(group);

        return studentGroupMapper.toResponse(savedGroup);
    }

    @Transactional(readOnly = true)
    public PageResponse<StudentGroupResponse> getAllGroups(int page, int size) {
        Page<StudentGroup> groupPage = studentGroupRepository.findAll(
                PageRequest.of(page, size)
        );

        Page<StudentGroupResponse> responsePage =
                groupPage.map(studentGroupMapper::toResponse);

        return new PageResponse<>(
                responsePage.getContent(),
                responsePage.getNumber(),
                responsePage.getSize(),
                responsePage.getTotalElements(),
                responsePage.getTotalPages()
        );
    }

    @Transactional(readOnly = true)
    public StudentGroupResponse getGroupById(Long id) {
        StudentGroup group = findGroupById(id);
        return studentGroupMapper.toResponse(group);
    }

    public StudentGroupResponse updateGroup(
            Long id,
            StudentGroupRequest request
    ) {
        StudentGroup group = findGroupById(id);
        group.setName(request.getName());

        StudentGroup savedGroup = studentGroupRepository.save(group);
        return studentGroupMapper.toResponse(savedGroup);
    }

    public void deleteGroup(Long id) {
        StudentGroup group = findGroupById(id);

        for (Student student : new HashSet<>(group.getStudents())) {
            if (student.getGroups().size() == 1) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Нельзя удалить группу: в ней есть студент, "
                                + "у которого нет других групп"
                );
            }

            student.removeGroup(group);
        }

        studentGroupRepository.delete(group);
    }

    private StudentGroup findGroupById(Long id) {
        return studentGroupRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Группа с id " + id + " не найдена"
                ));
    }
}