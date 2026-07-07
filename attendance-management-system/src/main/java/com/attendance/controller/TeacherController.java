package com.attendance.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.attendance.dto.AttendanceUpdateRequest;
import com.attendance.dto.DefaulterResponse;
import com.attendance.dto.LoginResponse;
import com.attendance.dto.StudentAttendanceSummary;
import com.attendance.dto.StudentRegistrationRequest;
import com.attendance.dto.TeacherDashboardResponse;
import com.attendance.dto.TeacherLoginRequest;
import com.attendance.dto.TeacherRegistrationRequest;
import com.attendance.dto.TeacherReportResponse;
import com.attendance.entity.Student;
import com.attendance.entity.Teacher;
import com.attendance.service.TeacherService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import com.attendance.service.PDFService;

import com.attendance.service.ExcelService;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {

    private final TeacherService teacherService;
    private final ExcelService excelService;
    private final PDFService pdfService;
    

    public TeacherController(
            TeacherService teacherService,
            ExcelService excelService,
            PDFService pdfService) {

        this.teacherService =
                teacherService;

        this.excelService =
                excelService;

        this.pdfService =
                pdfService;
    }
    @GetMapping("/batch/{batchNo}")
    public ResponseEntity<
            List<StudentAttendanceSummary>>
    getBatchAttendance(
            @PathVariable Integer batchNo) {

        return ResponseEntity.ok(
                teacherService.getBatchAttendance(
                        batchNo));
    }

    @GetMapping("/defaulters/{batchNo}")
    public ResponseEntity<
            List<DefaulterResponse>>
    getDefaulters(
            @PathVariable Integer batchNo) {

        return ResponseEntity.ok(
                teacherService.getDefaulters(
                        batchNo));
    }

    @PostMapping("/add-student")
    public ResponseEntity<Student> addStudent(
            @RequestBody
            StudentRegistrationRequest request) {

        return ResponseEntity.ok(
                teacherService.addStudent(
                        request));
    }

    @DeleteMapping("/student/{rollNo}")
    public ResponseEntity<String> removeStudent(
            @PathVariable String rollNo) {

        teacherService.removeStudent(
                rollNo);

        return ResponseEntity.ok(
                "Student removed successfully");
    }

    @PutMapping("/attendance/update")
    public ResponseEntity<String>
    updateAttendance(
            @RequestBody
            AttendanceUpdateRequest request) {

        return ResponseEntity.ok(
                teacherService.updateAttendance(
                        request));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse>
    loginTeacher(
            @RequestBody
            TeacherLoginRequest request) {

        return ResponseEntity.ok(
                teacherService.loginTeacher(
                        request.getEmail(),
                        request.getPassword()));
    }

    @PostMapping("/register")
    public ResponseEntity<Teacher>
    registerTeacher(
            @RequestBody
            TeacherRegistrationRequest request) {

        return ResponseEntity.ok(
                teacherService.registerTeacher(
                        request));
    }
    
    @GetMapping("/report/{batchNo}")
    public ResponseEntity<
            TeacherReportResponse>
    getReport(
            @PathVariable Integer batchNo) {

        return ResponseEntity.ok(
                teacherService
                        .getReport(batchNo));
    }
    
    @GetMapping("/export/excel/{batchNo}")
    public ResponseEntity<byte[]>
    exportExcel(
            @PathVariable Integer batchNo)
            throws Exception {

        byte[] excelFile =
                excelService
                        .generateAttendanceReport(
                                batchNo);

        return ResponseEntity.ok()

                .header(
                        HttpHeaders
                                .CONTENT_DISPOSITION,

                        "attachment; filename=attendance-report.xlsx")

                .contentType(
                        MediaType.parseMediaType(
                                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))

                .body(excelFile);
    }
    @GetMapping("/export/pdf/{batchNo}")
    public ResponseEntity<byte[]>
    exportPdf(
            @PathVariable Integer batchNo)
            throws Exception {

        byte[] pdfFile =
                pdfService
                        .generateAttendancePdf(
                                batchNo);

        return ResponseEntity.ok()

                .header(
                        HttpHeaders
                                .CONTENT_DISPOSITION,

                        "attachment; filename=attendance-report.pdf")

                .contentType(
                        MediaType.APPLICATION_PDF)

                .body(pdfFile);
    }
    
    @GetMapping("/dashboard/test")
    public String test() {
        return "Dashboard Working";
    }
    
    @GetMapping("/dashboard/{batchNo}")
    public ResponseEntity<TeacherDashboardResponse>
    getDashboard(
            @PathVariable Integer batchNo) {

        return ResponseEntity.ok(
                teacherService.getDashboard(
                        batchNo));
    }
    
    @PostMapping(
            "/send-defaulter-mails/{batchNo}")
    public ResponseEntity<String>
    sendDefaulterEmails(
            @PathVariable Integer batchNo) {

        return ResponseEntity.ok(
                teacherService
                        .sendDefaulterEmails(
                                batchNo));
    }
}