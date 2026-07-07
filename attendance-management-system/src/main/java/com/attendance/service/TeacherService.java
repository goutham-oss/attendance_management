package com.attendance.service;

import java.util.List;

import com.attendance.dto.StudentRegistrationRequest;
import com.attendance.dto.TeacherDashboardResponse;
import com.attendance.entity.Student;
import com.attendance.dto.StudentAttendanceSummary;
import com.attendance.dto.AttendanceUpdateRequest;
import com.attendance.dto.DefaulterResponse;
import com.attendance.dto.LoginResponse;
import com.attendance.entity.Teacher;
import com.attendance.dto.TeacherRegistrationRequest;
import com.attendance.dto.TeacherReportResponse;

public interface TeacherService {

    List<StudentAttendanceSummary> getBatchAttendance(
            Integer batchNo);
    
    List<DefaulterResponse>
    getDefaulters(Integer batchNo);
    
    String updateAttendance(
            AttendanceUpdateRequest request);

    Student addStudent(
            StudentRegistrationRequest request);
    
    Teacher registerTeacher(
            TeacherRegistrationRequest request);
    
    void removeStudent(String rollNo);
    
    TeacherReportResponse
    getReport(Integer batchNo);
    
    TeacherDashboardResponse
    getDashboard(Integer batchNo);
    
    LoginResponse loginTeacher(
            String email,
            String password);
    
    String sendDefaulterEmails(
            Integer batchNo);
}