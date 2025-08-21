package com.erp.modern_erp.repository;

import com.erp.modern_erp.entity.StudentRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRegistrationRepository extends JpaRepository<StudentRegistration, Long> {
    List<StudentRegistration> findByStudentId(Long studentId);
    List<StudentRegistration> findByCourseId(Long courseId);

    @Query("SELECT sr FROM StudentRegistration sr WHERE sr.student.id = ?1 AND sr.course.id = ?2")
    StudentRegistration findByStudentAndCourse(Long studentId, Long courseId);
}