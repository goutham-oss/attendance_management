package com.attendance.service.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.attendance.dto.AttendanceResponse;
import com.attendance.dto.QRScanRequest;
import com.attendance.dto.StudentAttendanceResponse;
import com.attendance.entity.Attendance;
import com.attendance.entity.QRSession;
import com.attendance.entity.Session;
import com.attendance.entity.Student;
import com.attendance.enums.AttendanceStatus;
import com.attendance.enums.SessionType;
import com.attendance.repository.AttendanceRepository;
import com.attendance.repository.SessionRepository;
import com.attendance.repository.StudentRepository;
import com.attendance.service.AttendanceService;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final SessionRepository sessionRepository;
    private final StudentRepository studentRepository;

    public AttendanceServiceImpl(
            AttendanceRepository attendanceRepository,
            SessionRepository sessionRepository,
            StudentRepository studentRepository) {

        this.attendanceRepository = attendanceRepository;
        this.sessionRepository = sessionRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    public String markAttendance(QRScanRequest request) {

        Student student = studentRepository
                .findByRollNo(request.getRollNo())
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));

        Session session =
                sessionRepository
                .findByQrToken(request.getToken())
                .orElseThrow(() ->
                    new RuntimeException("Invalid QR"));
        
        LocalDateTime expiryTime =
                session.getCreatedTime().plusMinutes(5);

        if (LocalDateTime.now().isAfter(expiryTime)) {

            session.setActive(false);
            sessionRepository.save(session);

            throw new RuntimeException("QR Expired");
        }

        if (!session.getActive()) {
            throw new RuntimeException("QR Expired");
        }

        
        if (!student.getBatchNo().equals(
                session.getBatchNo())) {

            throw new RuntimeException(
                    "QR does not belong to your batch");
        }

        boolean alreadyMarked =
                attendanceRepository
                .findByStudentAndAttendanceDateAndSessionType(
                        student,
                        session.getCreatedTime().toLocalDate(),
                        session.getSessionType())
                .isPresent();

        if (alreadyMarked) {
            throw new RuntimeException(
                    "Attendance already marked");
        }

        Attendance attendance = new Attendance();

        attendance.setStudent(student);

        attendance.setSession(session);

        attendance.setSessionType(
                session.getSessionType());

        attendance.setAttendanceDate(
                session.getCreatedTime().toLocalDate());

        attendance.setStatus(
                AttendanceStatus.PRESENT);

        attendance.setMarkedTime(
                LocalDateTime.now());

        attendanceRepository.save(attendance);

        return student.getName()
                + " Attendance Marked Successfully";
    }

	@Override
	public QRSession createSession(
	        Integer batchNo,
	        SessionType sessionType) {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public List<AttendanceResponse>
	getAttendanceBySession(Long sessionId) {

	    List<Attendance> attendances =
	            attendanceRepository
	            .findBySessionSessionId(sessionId);

	    List<AttendanceResponse> responseList =
	            new ArrayList<>();

	    for (Attendance attendance : attendances) {

	        AttendanceResponse response =
	                new AttendanceResponse();

	        response.setRollNo(
	                attendance.getStudent()
	                        .getRollNo());

	        response.setStudentName(
	                attendance.getStudent()
	                        .getName());

	        response.setStatus(
	                attendance.getStatus()
	                        .name());

	        responseList.add(response);
	    }

	    return responseList;
	}
    
	@Override
	public List<StudentAttendanceResponse>
	getStudentAttendance(String rollNo) {

		Student student =
		        studentRepository
		            .findByRollNo(rollNo)
		            .orElseThrow(() ->
		                new RuntimeException("Student not found"));

	    List<Attendance> attendanceList =
	            attendanceRepository.findByStudent(student);

	    return attendanceList.stream()
	            .map(this::convertToStudentAttendanceResponse)
	            .toList();
	}
	
	private StudentAttendanceResponse
	convertToStudentAttendanceResponse(
	        Attendance attendance) {

	    StudentAttendanceResponse response =
	            new StudentAttendanceResponse();

	    response.setDate(
	            attendance.getAttendanceDate());

	    response.setStatus(
	            attendance.getStatus().name());

	    response.setSessionType(
	            attendance.getSessionType().name());

	    return response;
	}
	
    
}