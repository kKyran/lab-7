package com.example.lab_5.controller;

import com.example.lab_5.dto.CourseDTO;
import com.example.lab_5.service.MyService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/courses-dto") // жаңа URL, Lab7 үшін
public class CourseDtoController {

    private final MyService service;

    public CourseDtoController(MyService service) {
        this.service = service;
    }

    @GetMapping
    public List<CourseDTO> getAllCourses() {
        return service.getAllCoursesDto();
    }

    @GetMapping("/{id}")
    public CourseDTO getCourseById(@PathVariable Long id) {
        return service.getCourseDtoById(id);
    }

    @PostMapping
    public CourseDTO addCourse(@RequestBody CourseDTO dto) {
        return service.saveCourseDto(dto);
    }

    @PutMapping("/{id}")
    public CourseDTO updateCourse(@PathVariable Long id, @RequestBody CourseDTO dto) {
        return service.updateCourseDto(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable Long id) {
        service.deleteCourse(id);
        return "Course deleted successfully (ID: " + id + ")";
    }
}
