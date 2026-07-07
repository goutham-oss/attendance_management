package com.attendance.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.attendance.enums.AttendanceStatus;
import com.attendance.enums.SessionType;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    name = "attendance",
    uniqueConstraints = {
        @UniqueConstraint(
            columnNames = {
                "student_roll_no",
                "attendance_date",
                "session_type"
            }
        )
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Attendance {

    public Session getSession() {
		return session;
	}

	public void setSession(Session session) {
		this.session = session;
	}

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long attendanceId;

    @ManyToOne
    @JoinColumn(name = "student_roll_no")
    private Student student;
    
    @ManyToOne
    @JoinColumn(name = "session_id")
    private Session session;

    @Enumerated(EnumType.STRING)
    private SessionType sessionType;

    private LocalDate attendanceDate;

    @Enumerated(EnumType.STRING)
    private AttendanceStatus status;

    private LocalDateTime markedTime;

	public Long getAttendanceId() {
		return attendanceId;
	}

	public void setAttendanceId(Long attendanceId) {
		this.attendanceId = attendanceId;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public SessionType getSessionType() {
		return sessionType;
	}

	public void setSessionType(SessionType sessionType) {
		this.sessionType = sessionType;
	}

	public LocalDate getAttendanceDate() {
		return attendanceDate;
	}

	public void setAttendanceDate(LocalDate attendanceDate) {
		this.attendanceDate = attendanceDate;
	}

	public AttendanceStatus getStatus() {
		return status;
	}

	public void setStatus(AttendanceStatus status) {
		this.status = status;
	}

	public LocalDateTime getMarkedTime() {
		return markedTime;
	}

	public void setMarkedTime(LocalDateTime markedTime) {
		this.markedTime = markedTime;
	}
	
	
}