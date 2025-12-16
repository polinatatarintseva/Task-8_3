package com.courses.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "courses")
@Getter
@Setter
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Название курса не может быть пустым")
    @Column(nullable = false)
    private String title;

    @NotBlank(message = "Имя преподавателя не может быть пустым")
    @Column(nullable = false)
    private String teacher;

    @Min(value = 1, message = "Количество часов должно быть больше 0")
    @Column(nullable = false)
    private Integer hours;

    public Course() {
    }

    public Course(String title, String teacher, Integer hours) {
        this.title = title;
        this.teacher = teacher;
        this.hours = hours;
    }

    // Явный сеттер id, чтобы не было ошибки в CourseService
    public void setId(Long id) {
        this.id = id;
    }
}
