package com.courses.config;

import com.courses.domain.Course;
import com.courses.repo.CourseRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataInitializer {

    @Autowired
    private CourseRepository courseRepository;

    @PostConstruct
    public void seed() {
        if (courseRepository.count() > 0) {
            return;
        }

        Course c1 = new Course("Основы Java", "Иван Петров", 40);
        Course c2 = new Course("Spring Boot", "Мария Соколова", 50);
        Course c3 = new Course("Базы данных", "Алексей Смирнов", 30);

        courseRepository.saveAll(Arrays.asList(c1, c2, c3));
    }
}
