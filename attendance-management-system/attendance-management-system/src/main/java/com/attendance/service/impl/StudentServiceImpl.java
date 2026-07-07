package com.attendance.service.impl;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.attendance.dto.AttendanceHistoryResponse;
import com.attendance.dto.AttendancePercentageResponse;
import com.attendance.dto.StudentRegistrationRequest;
import com.attendance.entity.Student;
import com.attendance.enums.AttendanceStatus;
import com.attendance.repository.AttendanceRepository;
import com.attendance.repository.StudentRepository;
import com.attendance.service.StudentService;

import java.util.ArrayList;
import java.util.List;
import com.attendance.entity.Attendance;
import com.attendance.dto.LoginResponse;
import com.attendance.security.JwtService;
import com.attendance.dto.StudentDashboardResponse;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    
    private final AttendanceRepository attendanceRepository;
    
    private final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder;

    public StudentServiceImpl(
            StudentRepository studentRepository,
            AttendanceRepository attendanceRepository,
            JwtService jwtService,
            BCryptPasswordEncoder passwordEncoder) {

        this.studentRepository = studentRepository;
        this.attendanceRepository = attendanceRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }
    
    

    @Override
    public Student registerStudent(StudentRegistrationRequest request) {

        if (studentRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        if (studentRepository.existsByMobile(request.getMobile())) {
            throw new RuntimeException("Mobile already exists");
        }

        Student student = new Student();

        student.setRollNo(request.getRollNo());
        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setMobile(request.getMobile());
        student.setPassword(
                passwordEncoder.encode(
                        request.getPassword()));
        student.setBatchNo(request.getBatchNo());
        student.setBranch(request.getBranch());
        student.setSection(request.getSection());
        student.setVerified(false);

        return studentRepository.save(student);
    }

    @Override
    public Student loginStudent(String rollNo, String password) {

        Student student = studentRepository
                .findByRollNo(rollNo)
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));
        
        if(!student.getVerified()) {

            throw new RuntimeException(
                    "Please verify your email first");
        }

        if(!passwordEncoder.matches(
                password,
                student.getPassword())) {

            throw new RuntimeException(
                    "Invalid Password");
        }

        return student;
    }
	
	@Override
	public AttendancePercentageResponse getAttendancePercentage(
	        String rollNo) {

	    Student student = studentRepository
	            .findByRollNo(rollNo)
	            .orElseThrow(() ->
	                    new RuntimeException("Student not found"));

	    long totalSessions =
	            attendanceRepository.countByStudent(student);

	    long attendedSessions =
	            attendanceRepository.countByStudentAndStatus(
	                    student,
	                    AttendanceStatus.PRESENT);

	    double percentage = 0;

	    if (totalSessions > 0) {
	        percentage =
	                ((double) attendedSessions
	                        / totalSessions) * 100;
	    }

	    AttendancePercentageResponse response =
	            new AttendancePercentageResponse();

	    response.setRollNo(student.getRollNo());
	    response.setTotalSessions(totalSessions);
	    response.setAttendedSessions(attendedSessions);
	    response.setPercentage(percentage);

	    return response;
	}
	
	@Override
	public List<AttendanceHistoryResponse>
	getAttendanceHistory(
	        String rollNo) {

	    Student student =
	            studentRepository
	                    .findByRollNo(rollNo)
	                    .orElseThrow(() ->
	                            new RuntimeException(
	                                    "Student not found"));

	    List<Attendance> records =
	            attendanceRepository
	                    .findByStudentOrderByAttendanceDateDesc(
	                            student);

	    List<AttendanceHistoryResponse>
	            response =
	            new ArrayList<>();

	    for (Attendance attendance
	            : records) {

	        AttendanceHistoryResponse dto =
	                new AttendanceHistoryResponse();

	        dto.setAttendanceDate(
	                attendance
	                        .getAttendanceDate());

	        dto.setSessionType(
	                attendance
	                        .getSessionType()
	                        .name());

	        dto.setStatus(
	                attendance
	                        .getStatus()
	                        .name());

	        response.add(dto);
	    }

	    return response;
	}

	@Override
	public LoginResponse loginStudentWithJWT(
	        String rollNo,
	        String password) {

	    Student student = studentRepository
	            .findByRollNo(rollNo)
	            .orElseThrow(() ->
	                    new RuntimeException(
	                            "Student not found"));

	    if(!student.getVerified()) {

	        throw new RuntimeException(
	                "Please verify your email first");
	    }

	    if(!passwordEncoder.matches(
	            password,
	            student.getPassword())) {

	        throw new RuntimeException(
	                "Invalid Password");
	    }

	    String token =
	            jwtService.generateToken(
	                    student.getRollNo(),
	                    "STUDENT");

	    LoginResponse response =
	            new LoginResponse();

	    response.setToken(token);
	    response.setRole("STUDENT");
	    response.setMessage(
	            "Login Successful");

	    return response;
	}
	
	@Override
	public StudentDashboardResponse
	getDashboard(String rollNo) {

	    Student student =
	            studentRepository
	                    .findByRollNo(rollNo)
	                    .orElseThrow(() ->
	                            new RuntimeException(
	                                    "Student not found"));

	    long totalClasses =
	            attendanceRepository
	                    .countByStudent(student);

	    long presentCount =
	            attendanceRepository
	                    .countByStudentAndStatus(
	                            student,
	                            AttendanceStatus.PRESENT);

	    double percentage = 0;

	    if (totalClasses > 0) {

	        percentage =
	                ((double) presentCount
	                        / totalClasses) * 100;
	    }

	    StudentDashboardResponse response =
	            new StudentDashboardResponse();

	    response.setName(
	            student.getName());

	    response.setRollNo(
	            student.getRollNo());

	    response.setBatchNo(
	            student.getBatchNo());

	    response.setPresentCount(
	            presentCount);

	    response.setTotalClasses(
	            totalClasses);

	    response.setAttendancePercentage(
	            Math.round(
	                    percentage * 100.0)
	                    / 100.0);

	    return response;
	}
	
	@Override
	public Student getStudentProfile(
	        String rollNo) {

	    return studentRepository
	            .findByRollNo(rollNo)
	            .orElseThrow(() ->
	                    new RuntimeException(
	                            "Student not found"));
	}
}