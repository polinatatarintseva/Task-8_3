package com.courses.service;

import com.courses.domain.Course;
import com.courses.repo.CourseRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository repo) {
        this.courseRepository = repo;
    }

    public List<Course> findAll() {
        return courseRepository.findAll();
    }

    public Course getById(@NotNull Long id) {
        return courseRepository.findById(id).orElseThrow();
    }

    public Course create(@Valid Course course) {
        course.setId(null);
        return courseRepository.save(course);
    }

    public Course update(@NotNull Long id, @Valid Course updated) {
        Course existing = getById(id);
        existing.setTitle(updated.getTitle());
        existing.setTeacher(updated.getTeacher());
        existing.setHours(updated.getHours());
        return courseRepository.save(existing);
    }

    public void delete(@NotNull Long id) {
        courseRepository.deleteById(id);
    }
}
