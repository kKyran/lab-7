package com.example.lab_5.controller;

import com.example.lab_5.entity.Course;
import com.example.lab_5.service.MyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseRestController {

    private final MyService service;

    public CourseRestController(MyService service) {
        this.service = service;
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return service.getAllCourses();
    }
    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable Long id) {
        return service.getCourseById(id);
    }


    @PostMapping
    public Course addCourse(@RequestBody Course course) {
        service.saveCourse(course);
        return course;
    }

    @PutMapping("/{id}")
    public Course updateCourse(@PathVariable Long id, @RequestBody Course updatedCourse) {
        Course existing = service.getCourseById(id);
        if (existing != null) {
            existing.setName(updatedCourse.getName());
            existing.setDescription(updatedCourse.getDescription());
            existing.setPrice(updatedCourse.getPrice());
            service.saveCourse(existing);
            return existing;
        } else {
            throw new RuntimeException("Course not found with ID: " + id);
        }
    }


    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable Long id) {
        service.deleteCourse(id);
        return "Course deleted successfully (ID: " + id + ")";
    }

}
