package com.andrey.education.service;

import com.andrey.education.repository.CourseScheduleRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ScheduleCleanupService {

    private final CourseScheduleRepository courseScheduleRepository;

    public ScheduleCleanupService(
            CourseScheduleRepository courseScheduleRepository
    ) {
        this.courseScheduleRepository = courseScheduleRepository;
    }

    @Scheduled(cron = "0 0 3 * * *")
    @Transactional
    public void deleteOldSchedules() {
        LocalDateTime oneYearAgo = LocalDateTime.now().minusYears(1);
        courseScheduleRepository.deleteByEndAtBefore(oneYearAgo);
    }
}