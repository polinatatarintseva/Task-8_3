package com.courses.repo;

import com.courses.domain.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByTitleContainingIgnoreCase(String title);

    List<Course> findByTeacherContainingIgnoreCase(String teacher);

    List<Course> findByHours(Integer hours);

    List<Course> findByHoursGreaterThanEqual(Integer hours);
}
