package com.andrey.education.service;

import com.andrey.education.dto.CourseRequest;
import com.andrey.education.dto.CourseResponse;
import com.andrey.education.dto.PageResponse;
import com.andrey.education.entity.Course;
import com.andrey.education.entity.Teacher;
import com.andrey.education.exception.ResourceNotFoundException;
import com.andrey.education.mapper.CourseMapper;
import com.andrey.education.repository.CourseRepository;
import com.andrey.education.repository.TeacherRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;
    private final CourseMapper courseMapper;

    public CourseService(
            CourseRepository courseRepository,
            TeacherRepository teacherRepository,
            CourseMapper courseMapper
    ) {
        this.courseRepository = courseRepository;
        this.teacherRepository = teacherRepository;
        this.courseMapper = courseMapper;
    }

    public CourseResponse createCourse(CourseRequest request) {
        Teacher teacher = findTeacherById(request.getTeacherId());

        Course course = courseMapper.toEntity(request);
        course.setTeacher(teacher);

        Course savedCourse = courseRepository.save(course);
        return courseMapper.toResponse(savedCourse);
    }

    public PageResponse<CourseResponse> getAllCourses(int page, int size) {
        Page<Course> coursePage = courseRepository.findAll(
                PageRequest.of(page, size)
        );

        Page<CourseResponse> responsePage =
                coursePage.map(courseMapper::toResponse);

        return new PageResponse<>(
                responsePage.getContent(),
                responsePage.getNumber(),
                responsePage.getSize(),
                responsePage.getTotalElements(),
                responsePage.getTotalPages()
        );
    }

    public CourseResponse getCourseById(Long id) {
        Course course = findCourseById(id);
        return courseMapper.toResponse(course);
    }

    public CourseResponse updateCourse(Long id, CourseRequest request) {
        Course course = findCourseById(id);
        Teacher teacher = findTeacherById(request.getTeacherId());

        course.setName(request.getName());
        course.setDescription(request.getDescription());
        course.setTeacher(teacher);

        Course savedCourse = courseRepository.save(course);
        return courseMapper.toResponse(savedCourse);
    }

    public void deleteCourse(Long id) {
        Course course = findCourseById(id);
        courseRepository.delete(course);
    }

    private Course findCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Курс с id " + id + " не найден"
                ));
    }

    private Teacher findTeacherById(Long id) {
        return teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Преподаватель с id " + id + " не найден"
                ));
    }
}