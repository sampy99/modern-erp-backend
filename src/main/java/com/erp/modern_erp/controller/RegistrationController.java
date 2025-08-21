package com.erp.modern_erp.controller;

import com.erp.modern_erp.entity.StudentRegistration;
import com.erp.modern_erp.repository.StudentRegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registrations")
@CrossOrigin(origins = "http://localhost:3000")
public class RegistrationController {

    @Autowired
    private StudentRegistrationRepository registrationRepository;

    @GetMapping
    public List<StudentRegistration> getAllRegistrations() {
        return registrationRepository.findAll();
    }

    @GetMapping("/student/{studentId}")
    public List<StudentRegistration> getRegistrationsByStudent(@PathVariable Long studentId) {
        return registrationRepository.findByStudentId(studentId);
    }

    @GetMapping("/course/{courseId}")
    public List<StudentRegistration> getRegistrationsByCourse(@PathVariable Long courseId) {
        return registrationRepository.findByCourseId(courseId);
    }

    @PostMapping
    public StudentRegistration createRegistration(@RequestBody StudentRegistration registration) {
        return registrationRepository.save(registration);
    }

    @PutMapping("/{id}/grade")
    public ResponseEntity<StudentRegistration> updateGrade(@PathVariable Long id, @RequestBody Double grade) {
        return registrationRepository.findById(id)
                .map(registration -> {
                    registration.setGrade(grade);
                    return ResponseEntity.ok(registrationRepository.save(registration));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}