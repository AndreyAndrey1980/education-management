package com.andrey.education.service;

import com.andrey.education.dto.PageResponse;
import com.andrey.education.dto.ScheduleRequest;
import com.andrey.education.dto.ScheduleResponse;
import com.andrey.education.entity.Course;
import com.andrey.education.entity.CourseSchedule;
import com.andrey.education.entity.StudentGroup;
import com.andrey.education.entity.Teacher;
import com.andrey.education.exception.ResourceNotFoundException;
import com.andrey.education.mapper.CourseScheduleMapper;
import com.andrey.education.repository.CourseRepository;
import com.andrey.education.repository.CourseScheduleRepository;
import com.andrey.education.repository.StudentGroupRepository;
import com.andrey.education.repository.TeacherRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CourseScheduleService {

    private final CourseScheduleRepository courseScheduleRepository;
    private final StudentGroupRepository studentGroupRepository;
    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;
    private final CourseScheduleMapper courseScheduleMapper;

    public CourseScheduleService(
            CourseScheduleRepository courseScheduleRepository,
            StudentGroupRepository studentGroupRepository,
            CourseRepository courseRepository,
            TeacherRepository teacherRepository,
            CourseScheduleMapper courseScheduleMapper
    ) {
        this.courseScheduleRepository = courseScheduleRepository;
        this.studentGroupRepository = studentGroupRepository;
        this.courseRepository = courseRepository;
        this.teacherRepository = teacherRepository;
        this.courseScheduleMapper = courseScheduleMapper;
    }

    public ScheduleResponse createSchedule(ScheduleRequest request) {
        validateTime(request);

        StudentGroup group = findGroupById(request.getGroupId());
        Course course = findCourseById(request.getCourseId());
        Teacher teacher = course.getTeacher();

        CourseSchedule schedule = courseScheduleMapper.toEntity(request);
        schedule.setGroup(group);
        schedule.setCourse(course);
        schedule.setTeacher(teacher);

        CourseSchedule savedSchedule =
                courseScheduleRepository.save(schedule);

        return courseScheduleMapper.toResponse(savedSchedule);
    }

    @Transactional(readOnly = true)
    public PageResponse<ScheduleResponse> getAllSchedules(int page, int size) {
        Page<CourseSchedule> schedulePage =
                courseScheduleRepository.findAll(PageRequest.of(page, size));

        return toPageResponse(schedulePage);
    }

    @Transactional(readOnly = true)
    public ScheduleResponse getScheduleById(Long id) {
        CourseSchedule schedule = findScheduleById(id);
        return courseScheduleMapper.toResponse(schedule);
    }

    public ScheduleResponse updateSchedule(
            Long id,
            ScheduleRequest request
    ) {
        validateTime(request);

        CourseSchedule schedule = findScheduleById(id);
        StudentGroup group = findGroupById(request.getGroupId());
        Course course = findCourseById(request.getCourseId());
        Teacher teacher = course.getTeacher();

        schedule.setGroup(group);
        schedule.setCourse(course);
        schedule.setTeacher(teacher);
        schedule.setStartAt(request.getStartAt());
        schedule.setEndAt(request.getEndAt());

        CourseSchedule savedSchedule =
                courseScheduleRepository.save(schedule);

        return courseScheduleMapper.toResponse(savedSchedule);
    }

    @Transactional(readOnly = true)
    public PageResponse<ScheduleResponse> getSchedulesByGroup(
            Long groupId,
            int page,
            int size
    ) {
        findGroupById(groupId);

        Page<CourseSchedule> schedulePage =
                courseScheduleRepository.findByGroup_IdOrderByStartAtAsc(
                        groupId,
                        PageRequest.of(page, size)
                );

        return toPageResponse(schedulePage);
    }

    @Transactional(readOnly = true)
    public PageResponse<ScheduleResponse> getSchedulesByTeacher(
            Long teacherId,
            int page,
            int size
    ) {
        findTeacherById(teacherId);

        Page<CourseSchedule> schedulePage =
                courseScheduleRepository.findByTeacher_IdOrderByStartAtAsc(
                        teacherId,
                        PageRequest.of(page, size)
                );

        return toPageResponse(schedulePage);
    }

    public void deleteSchedule(Long id) {
        CourseSchedule schedule = findScheduleById(id);
        courseScheduleRepository.delete(schedule);
    }

    private PageResponse<ScheduleResponse> toPageResponse(
            Page<CourseSchedule> schedulePage
    ) {
        Page<ScheduleResponse> responsePage =
                schedulePage.map(courseScheduleMapper::toResponse);

        return new PageResponse<>(
                responsePage.getContent(),
                responsePage.getNumber(),
                responsePage.getSize(),
                responsePage.getTotalElements(),
                responsePage.getTotalPages()
        );
    }

    private CourseSchedule findScheduleById(Long id) {
        return courseScheduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Занятие с id " + id + " не найдено"
                ));
    }

    private StudentGroup findGroupById(Long id) {
        return studentGroupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Группа с id " + id + " не найдена"
                ));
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

    private void validateTime(ScheduleRequest request) {
        if (!request.getStartAt().isBefore(request.getEndAt())) {
            throw new IllegalArgumentException(
                    "Время начала должно быть раньше времени окончания"
            );
        }
    }
}