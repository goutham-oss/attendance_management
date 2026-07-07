package com.attendance.service.impl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.attendance.dto.StudentAttendanceSummary;
import com.attendance.dto.StudentRegistrationRequest;
import com.attendance.dto.TeacherDashboardResponse;
import com.attendance.dto.TeacherRegistrationRequest;
import com.attendance.dto.TeacherReportResponse;
import com.attendance.entity.Student;
import com.attendance.enums.AttendanceStatus;
import com.attendance.repository.AttendanceRepository;
import com.attendance.repository.StudentRepository;
import com.attendance.service.StudentService;
import com.attendance.service.TeacherService;
import com.attendance.dto.AttendanceUpdateRequest;
import com.attendance.dto.DefaulterResponse;
import com.attendance.entity.Attendance;
import com.attendance.enums.SessionType;
import com.attendance.dto.LoginResponse;
import com.attendance.security.JwtService;
import com.attendance.repository.TeacherRepository;
import com.attendance.entity.Teacher;
import com.attendance.service.EmailService;

@Service
public class TeacherServiceImpl implements TeacherService {

    private final StudentRepository studentRepository;
    private final AttendanceRepository attendanceRepository;
    private final StudentService studentService;
    private final JwtService jwtService;
    private final TeacherRepository teacherRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final EmailService emailService;
    

    public TeacherServiceImpl(
            StudentRepository studentRepository,
            AttendanceRepository attendanceRepository,
            StudentService studentService,
            TeacherRepository teacherRepository,
            BCryptPasswordEncoder passwordEncoder,
            EmailService emailService,
            JwtService jwtService) {

        this.studentRepository = studentRepository;
        this.attendanceRepository = attendanceRepository;
        this.studentService = studentService;
        this.teacherRepository = teacherRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
		this.emailService = emailService;
    }
    @Override
    public List<StudentAttendanceSummary>
    getBatchAttendance(Integer batchNo) {

        List<Student> students =
                studentRepository.findByBatchNo(batchNo);

        List<StudentAttendanceSummary> response =
                new ArrayList<>();

        for(Student student : students) {

            long totalSessions =
                    attendanceRepository
                    .countByStudent(student);

            long attendedSessions =
                    attendanceRepository
                    .countByStudentAndStatus(
                            student,
                            AttendanceStatus.PRESENT);

            double percentage = 0;

            if(totalSessions > 0) {
                percentage =
                        ((double) attendedSessions
                                / totalSessions) * 100;
            }

            StudentAttendanceSummary dto =
                    new StudentAttendanceSummary();

            dto.setRollNo(student.getRollNo());
            dto.setName(student.getName());
            dto.setBatchNo(student.getBatchNo());
            dto.setPercentage(percentage);

            response.add(dto);
        }

        return response;
    }

	@Override
	public Student addStudent(
	        StudentRegistrationRequest request) {

	    return studentService.registerStudent(request);
	}
	
	@Override
	public void removeStudent(String rollNo) {

	    Student student = studentRepository
	            .findByRollNo(rollNo)
	            .orElseThrow(() ->
	                    new RuntimeException(
	                            "Student not found"));

	    studentRepository.delete(student);
	}
	
	@Override
	public String updateAttendance(
	        AttendanceUpdateRequest request) {

	    Student student = studentRepository
	            .findByRollNo(request.getRollNo())
	            .orElseThrow(() ->
	                    new RuntimeException(
	                            "Student not found"));

	    Attendance attendance =
	            attendanceRepository
	            .findByStudentAndAttendanceDateAndSessionType(
	                    student,
	                    request.getAttendanceDate(),
	                    request.getSessionType())
	            .orElseThrow(() ->
	                    new RuntimeException(
	                            "Attendance record not found"));

	    attendance.setStatus(
	            request.getStatus());

	    attendanceRepository.save(attendance);

	    return "Attendance updated successfully";
	}
	
	@Override
	public LoginResponse loginTeacher(
	        String email,
	        String password) {

	    Teacher teacher =
	            teacherRepository
	            .findByEmail(email)
	            .orElseThrow(() ->
	                    new RuntimeException(
	                            "Teacher not found"));

	    if(!passwordEncoder.matches(
	            password,
	            teacher.getPassword())) {

	        throw new RuntimeException(
	                "Invalid Password");
	    }

	    String token =
	            jwtService.generateToken(
	                    teacher.getEmail(),
	                    teacher.getRole().name());
	    LoginResponse response =
	            new LoginResponse();


	    response.setRole(
	            teacher.getRole().name());


	    response.setToken(token);

	    response.setMessage(
	            "Login Successful");

	    return response;
	}
	
	@Override
	public Teacher registerTeacher(
	        TeacherRegistrationRequest request) {

	    if(teacherRepository.findByEmail(
	            request.getEmail()).isPresent()) {

	        throw new RuntimeException(
	                "Teacher already exists");
	    }

	    Teacher teacher = new Teacher();

	    teacher.setName(
	            request.getName());

	    teacher.setEmail(
	            request.getEmail());

	    teacher.setPassword(
	            passwordEncoder.encode(
	                    request.getPassword()));

	    teacher.setRole(
	            request.getRole());

	    return teacherRepository.save(
	            teacher);
	}
	
	@Override
	public List<DefaulterResponse>
	getDefaulters(Integer batchNo) {

	    List<Student> students =
	            studentRepository
	                    .findByBatchNo(batchNo);

	    List<DefaulterResponse> result =
	            new ArrayList<>();

	    for (Student student : students) {

	        long totalClasses =
	                attendanceRepository
	                        .countByStudent(student);

	        long presentClasses =
	                attendanceRepository
	                        .countByStudentAndStatus(
	                                student,
	                                AttendanceStatus.PRESENT);

	        double percentage = 0;

	        if (totalClasses > 0) {

	            percentage =
	                    ((double) presentClasses
	                            / totalClasses) * 100;
	        }

	        if (percentage < 75) {

	            DefaulterResponse dto =
	                    new DefaulterResponse();

	            dto.setRollNo(
	                    student.getRollNo());

	            dto.setName(
	                    student.getName());

	            dto.setAttendancePercentage(
	                    Math.round(
	                            percentage * 100.0)
	                            / 100.0);

	            result.add(dto);
	        }
	    }

	    return result;
	}
	
	@Override
	public TeacherReportResponse
	getReport(Integer batchNo) {

	    List<Student> students =
	            studentRepository
	                    .findByBatchNo(batchNo);

	    long totalStudents =
	            students.size();

	    long presentToday =
	            attendanceRepository
	                    .countByAttendanceDateAndStatus(
	                            LocalDate.now(),
	                            AttendanceStatus.PRESENT);

	    long absentToday =
	            attendanceRepository
	                    .countByAttendanceDateAndStatus(
	                            LocalDate.now(),
	                            AttendanceStatus.ABSENT);

	    double totalPercentage = 0;

	    for (Student student : students) {

	        long totalClasses =
	                attendanceRepository
	                        .countByStudent(student);

	        long presentClasses =
	                attendanceRepository
	                        .countByStudentAndStatus(
	                                student,
	                                AttendanceStatus.PRESENT);

	        double percentage = 0;

	        if (totalClasses > 0) {

	            percentage =
	                    ((double) presentClasses
	                            / totalClasses) * 100;
	        }

	        totalPercentage += percentage;
	    }

	    double averageAttendance = 0;

	    if (totalStudents > 0) {

	        averageAttendance =
	                totalPercentage
	                        / totalStudents;
	    }

	    TeacherReportResponse response =
	            new TeacherReportResponse();

	    response.setBatchNo(batchNo);
	    response.setTotalStudents(totalStudents);
	    response.setPresentToday(presentToday);
	    response.setAbsentToday(absentToday);

	    response.setAverageAttendance(
	            Math.round(
	                    averageAttendance * 100.0)
	                    / 100.0);

	    return response;
	}
	
	@Override
	public TeacherDashboardResponse
	getDashboard(Integer batchNo) {

	    List<Student> students =
	            studentRepository
	                    .findByBatchNo(batchNo);

	    long totalStudents =
	            students.size();

	    long presentToday = 0;
	    long absentToday = 0;
	    long defaulters = 0;

	    double totalPercentage = 0;

	    for (Student student : students) {

	        long totalClasses =
	                attendanceRepository
	                        .countByStudent(student);

	        long presentClasses =
	                attendanceRepository
	                        .countByStudentAndStatus(
	                                student,
	                                AttendanceStatus.PRESENT);

	        double percentage = 0;

	        if (totalClasses > 0) {

	            percentage =
	                    ((double) presentClasses
	                            / totalClasses) * 100;
	        }

	        totalPercentage += percentage;

	        if (percentage < 75) {
	            defaulters++;
	        }

	        long todayPresent =
	                attendanceRepository
	                        .countByStudentAndAttendanceDateAndStatus(
	                                student,
	                                LocalDate.now(),
	                                AttendanceStatus.PRESENT);

	        long todayAbsent =
	                attendanceRepository
	                        .countByStudentAndAttendanceDateAndStatus(
	                                student,
	                                LocalDate.now(),
	                                AttendanceStatus.ABSENT);

	        presentToday += todayPresent;
	        absentToday += todayAbsent;
	    }

	    double averageAttendance = 0;

	    if (totalStudents > 0) {

	        averageAttendance =
	                totalPercentage
	                        / totalStudents;
	    }

	    TeacherDashboardResponse response =
	            new TeacherDashboardResponse();

	    response.setTotalStudents(
	            totalStudents);

	    response.setPresentToday(
	            presentToday);

	    response.setAbsentToday(
	            absentToday);

	    response.setDefaulters(
	            defaulters);

	    response.setAverageAttendance(
	            Math.round(
	                    averageAttendance * 100.0)
	                    / 100.0);

	    return response;
	}
	
	@Override
	public String sendDefaulterEmails(
	        Integer batchNo) {

	    List<Student> students =
	            studentRepository
	                    .findByBatchNo(batchNo);

	    for(Student student : students) {
	    	long totalClasses =
	    	        attendanceRepository
	    	                .countByStudent(student);

	    	long presentClasses =
	    	        attendanceRepository
	    	                .countByStudentAndStatus(
	    	                        student,
	    	                        AttendanceStatus.PRESENT);

	    	double percentage = 0;

	    	if(totalClasses > 0) {

	    	    percentage =
	    	            ((double) presentClasses
	    	                    / totalClasses) * 100;
	    	}
	        if(percentage < 75) {

	            emailService
	                    .sendAttendanceWarning(
	                            student.getEmail(),
	                            student.getName(),
	                            percentage);
	        }
	    }

	    return "Warning emails sent";
	}
}