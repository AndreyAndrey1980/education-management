package com.andrey.education.repository;

import com.andrey.education.entity.CourseSchedule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface CourseScheduleRepository
        extends JpaRepository<CourseSchedule, Long> {

    Page<CourseSchedule> findByGroup_IdOrderByStartAtAsc(
            Long groupId,
            Pageable pageable
    );

    Page<CourseSchedule> findByTeacher_IdOrderByStartAtAsc(
            Long teacherId,
            Pageable pageable
    );

    long deleteByEndAtBefore(LocalDateTime dateTime);
}