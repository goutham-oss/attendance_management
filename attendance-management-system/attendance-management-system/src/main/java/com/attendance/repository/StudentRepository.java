package com.attendance.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.attendance.entity.Student;

public interface StudentRepository
        extends JpaRepository<Student, String> {

    Optional<Student> findByEmail(String email);

    Optional<Student> findByMobile(String mobile);
    
    Optional<Student> findByRollNo(String rollNo);
    
    List<Student> findByBatchNo(Integer batchNo);

    boolean existsByEmail(String email);

    boolean existsByMobile(String mobile);
}