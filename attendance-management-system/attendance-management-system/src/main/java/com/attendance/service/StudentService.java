package com.attendance.service;

import com.attendance.dto.AttendancePercentageResponse;
import com.attendance.dto.StudentRegistrationRequest;
import com.attendance.entity.Student;
import java.util.List;
import com.attendance.entity.Attendance;
import com.attendance.dto.LoginResponse;
import com.attendance.dto.StudentDashboardResponse;
import com.attendance.dto.AttendanceHistoryResponse;

public interface StudentService {

    Student registerStudent(StudentRegistrationRequest request);
    
    Student loginStudent(String rollNo, String password);
    
    AttendancePercentageResponse getAttendancePercentage(
            String rollNo);
    
    List<AttendanceHistoryResponse>
    getAttendanceHistory(
            String rollNo);
    
    
    
    LoginResponse loginStudentWithJWT(
            String rollNo,
            String password);
    
    StudentDashboardResponse
    getDashboard(String rollNo);
    
    Student getStudentProfile(String rollNo);
}
