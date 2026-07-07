package com.attendance.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.attendance.entity.Attendance;
import com.attendance.entity.Student;
import com.attendance.enums.AttendanceStatus;
import com.attendance.enums.SessionType;


public interface AttendanceRepository
        extends JpaRepository<Attendance, Long> {
	

    Optional<Attendance> findByStudentAndAttendanceDateAndSessionType(
            Student student,
            LocalDate attendanceDate,
            SessionType sessionType);
    
    long countByStudent(Student student);

    long countByStudentAndStatus(
            Student student,
            AttendanceStatus status);
    
    long countByAttendanceDateAndStatus(
            LocalDate attendanceDate,
            AttendanceStatus status);
    
    long countByStudentAndAttendanceDateAndStatus(
            Student student,
            LocalDate attendanceDate,
            AttendanceStatus status);
    
    List<Attendance> findByStudent(Student student);
    
    List<Attendance>
    findByStudentOrderByAttendanceDateDesc(
            Student student);
    
    List<Attendance> findBySessionSessionId(Long sessionId);
}