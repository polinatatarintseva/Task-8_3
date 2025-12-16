package com.courses.controller;

import com.courses.domain.Course;
import com.courses.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService service) {
        this.courseService = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("courses", courseService.findAll());
        model.addAttribute("course", new Course());
        return "courses/list";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public String create(@Valid @ModelAttribute("course") Course course,
                         BindingResult result,
                         Model model) {

        if (result.hasErrors()) {
            model.addAttribute("courses", courseService.findAll());
            return "courses/list";
        }
        courseService.create(course);
        return "redirect:/courses";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable("id") Long id) {
        courseService.delete(id);
        return "redirect:/courses";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("course", courseService.getById(id));
        return "courses/edit";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{id}")
    public String update(@PathVariable("id") Long id,
                         @Valid @ModelAttribute("course") Course course,
                         BindingResult result,
                         Model model) {
        if (result.hasErrors()) {
            model.addAttribute("course", course);
            return "courses/edit";
        }
        courseService.update(id, course);
        return "redirect:/courses";
    }
}
