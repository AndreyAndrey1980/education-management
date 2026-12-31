package com.andrey.education.service;

import com.andrey.education.dto.PageResponse;
import com.andrey.education.dto.StudentRequest;
import com.andrey.education.dto.StudentResponse;
import com.andrey.education.entity.Student;
import com.andrey.education.entity.StudentGroup;
import com.andrey.education.exception.ResourceNotFoundException;
import com.andrey.education.mapper.StudentMapper;
import com.andrey.education.repository.StudentGroupRepository;
import com.andrey.education.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentGroupRepository studentGroupRepository;
    private final StudentMapper studentMapper;

    public StudentService(
            StudentRepository studentRepository,
            StudentGroupRepository studentGroupRepository,
            StudentMapper studentMapper
    ) {
        this.studentRepository = studentRepository;
        this.studentGroupRepository = studentGroupRepository;
        this.studentMapper = studentMapper;
    }

    public StudentResponse createStudent(StudentRequest request) {
        Student student = studentMapper.toEntity(request);

        Set<StudentGroup> groups = findGroupsByIds(request.getGroupIds());

        for (StudentGroup group : groups) {
            student.addGroup(group);
        }

        Student savedStudent = studentRepository.save(student);
        return studentMapper.toResponse(savedStudent);
    }

    @Transactional(readOnly = true)
    public PageResponse<StudentResponse> getAllStudents(int page, int size) {
        Page<Student> studentPage = studentRepository.findAll(
                PageRequest.of(page, size)
        );

        Page<StudentResponse> responsePage =
                studentPage.map(studentMapper::toResponse);

        return new PageResponse<>(
                responsePage.getContent(),
                responsePage.getNumber(),
                responsePage.getSize(),
                responsePage.getTotalElements(),
                responsePage.getTotalPages()
        );
    }

    @Transactional(readOnly = true)
    public StudentResponse getStudentById(Long id) {
        Student student = findStudentById(id);
        return studentMapper.toResponse(student);
    }

    public StudentResponse updateStudent(Long id, StudentRequest request) {
        Student student = findStudentById(id);

        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setEmail(request.getEmail());

        Set<StudentGroup> requestedGroups =
                findGroupsByIds(request.getGroupIds());

        Set<StudentGroup> currentGroups =
                new HashSet<>(student.getGroups());

        for (StudentGroup currentGroup : currentGroups) {
            if (!requestedGroups.contains(currentGroup)) {
                student.removeGroup(currentGroup);
            }
        }

        for (StudentGroup requestedGroup : requestedGroups) {
            if (!student.getGroups().contains(requestedGroup)) {
                student.addGroup(requestedGroup);
            }
        }

        Student savedStudent = studentRepository.save(student);
        return studentMapper.toResponse(savedStudent);
    }

    public void deleteStudent(Long id) {
        Student student = findStudentById(id);
        studentRepository.delete(student);
    }

    private Student findStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Студент с id " + id + " не найден"
                ));
    }

    private Set<StudentGroup> findGroupsByIds(Set<Long> groupIds) {
        List<StudentGroup> foundGroups =
                studentGroupRepository.findAllById(groupIds);

        if (foundGroups.size() != groupIds.size()) {
            Set<Long> foundIds = foundGroups.stream()
                    .map(StudentGroup::getId)
                    .collect(Collectors.toSet());

            Set<Long> missingIds = new HashSet<>(groupIds);
            missingIds.removeAll(foundIds);

            throw new ResourceNotFoundException(
                    "Группы не найдены: " + missingIds
            );
        }

        return new HashSet<>(foundGroups);
    }
}