package com.attendance.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.attendance.dto.AttendanceHistoryResponse;
import com.attendance.dto.AttendancePercentageResponse;
import com.attendance.dto.StudentLoginRequest;
import com.attendance.dto.StudentRegistrationRequest;
import com.attendance.entity.Student;
import com.attendance.service.StudentService;
import java.util.List;
import com.attendance.entity.Attendance;
import com.attendance.dto.StudentResponse;
import com.attendance.dto.LoginResponse;
import com.attendance.dto.StudentDashboardResponse;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/register")
    public ResponseEntity<Student> register(
            @RequestBody StudentRegistrationRequest request) {

        return ResponseEntity.ok(
                studentService.registerStudent(request));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody StudentLoginRequest request) {

        return ResponseEntity.ok(
                studentService.loginStudentWithJWT(
                        request.getRollNo(),
                        request.getPassword()));
    }
    
    @GetMapping("/attendance-percentage/{rollNo}")
    public ResponseEntity<AttendancePercentageResponse>
    getAttendancePercentage(
            @PathVariable String rollNo) {

        return ResponseEntity.ok(
                studentService.getAttendancePercentage(
                        rollNo));
    }
    
    @GetMapping("/history/{rollNo}")
    public ResponseEntity<
            List<AttendanceHistoryResponse>>
    getAttendanceHistory(
            @PathVariable String rollNo) {

        return ResponseEntity.ok(
                studentService
                        .getAttendanceHistory(
                                rollNo));
    }
    
    @GetMapping("/dashboard/{rollNo}")
    public ResponseEntity<StudentDashboardResponse>
    getDashboard(
            @PathVariable String rollNo) {

        return ResponseEntity.ok(
                studentService
                        .getDashboard(
                                rollNo));
    }
    
    @GetMapping("/profile/{rollNo}")
    public ResponseEntity<Student>
    getProfile(
            @PathVariable String rollNo) {

        return ResponseEntity.ok(
                studentService
                        .getStudentProfile(
                                rollNo));
    }
}