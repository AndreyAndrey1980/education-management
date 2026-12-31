package com.andrey.education.service;

import com.andrey.education.dto.PageResponse;
import com.andrey.education.dto.TeacherRequest;
import com.andrey.education.dto.TeacherResponse;
import com.andrey.education.entity.Teacher;
import com.andrey.education.exception.ResourceNotFoundException;
import com.andrey.education.mapper.TeacherMapper;
import com.andrey.education.repository.TeacherRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;

    public TeacherService(
            TeacherRepository teacherRepository,
            TeacherMapper teacherMapper
    ) {
        this.teacherRepository = teacherRepository;
        this.teacherMapper = teacherMapper;
    }

    public TeacherResponse createTeacher(TeacherRequest request) {
        Teacher teacher = teacherMapper.toEntity(request);
        Teacher savedTeacher = teacherRepository.save(teacher);
        return teacherMapper.toResponse(savedTeacher);
    }

    public PageResponse<TeacherResponse> getAllTeachers(int page, int size) {
        Page<Teacher> teacherPage = teacherRepository.findAll(
                PageRequest.of(page, size)
        );

        Page<TeacherResponse> responsePage =
                teacherPage.map(teacherMapper::toResponse);

        return new PageResponse<>(
                responsePage.getContent(),
                responsePage.getNumber(),
                responsePage.getSize(),
                responsePage.getTotalElements(),
                responsePage.getTotalPages()
        );
    }

    public TeacherResponse getTeacherById(Long id) {
        Teacher teacher = findTeacherById(id);
        return teacherMapper.toResponse(teacher);
    }

    public TeacherResponse updateTeacher(Long id, TeacherRequest request) {
        Teacher teacher = findTeacherById(id);

        teacher.setFirstName(request.getFirstName());
        teacher.setLastName(request.getLastName());

        Teacher savedTeacher = teacherRepository.save(teacher);
        return teacherMapper.toResponse(savedTeacher);
    }

    public void deleteTeacher(Long id) {
        Teacher teacher = findTeacherById(id);
        teacherRepository.delete(teacher);
    }

    private Teacher findTeacherById(Long id) {
        return teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Преподаватель с id " + id + " не найден"
                ));
    }
}