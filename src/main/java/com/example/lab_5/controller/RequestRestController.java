package com.example.lab_5.controller;

import com.example.lab_5.entity.Request;
import com.example.lab_5.entity.Course;
import com.example.lab_5.service.MyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
public class RequestRestController {

    private final MyService service;

    public RequestRestController(MyService service) {
        this.service = service;
    }

    @GetMapping
    public List<Request> getAllRequests() {
        return service.getAllRequests();
    }

    @GetMapping(params = "handled")
    public List<Request> getRequestsByHandled(@RequestParam boolean handled) {
        return service.getRequestsByHandled(handled);
    }

    @GetMapping("/{id}")
    public Request getRequestById(@PathVariable Long id) {
        return service.getRequestById(id);
    }

    @PostMapping
    public Request addRequest(@RequestBody Request request) {
        if (request.getCourse() != null && request.getCourse().getId() != null) {
            Course course = service.getCourseById(request.getCourse().getId());
            request.setCourse(course);
        }
        service.saveRequest(request);
        return request;
    }

    @PutMapping("/{id}")
    public Request updateRequest(@PathVariable Long id, @RequestBody Request updatedRequest) {
        Request existing = service.getRequestById(id);
        if (existing != null) {
            existing.setUserName(updatedRequest.getUserName());
            existing.setCommentary(updatedRequest.getCommentary());
            existing.setPhone(updatedRequest.getPhone());
            existing.setHandled(updatedRequest.isHandled());
            if (updatedRequest.getCourse() != null && updatedRequest.getCourse().getId() != null) {
                Course course = service.getCourseById(updatedRequest.getCourse().getId());
                existing.setCourse(course);
            }
            service.saveRequest(existing);
        }
        return existing;
    }


    @DeleteMapping("/{id}")
    public String deleteRequest(@PathVariable Long id) {
        service.deleteRequest(id);
        return "Request deleted successfully (ID: " + id + ")";
    }
}
