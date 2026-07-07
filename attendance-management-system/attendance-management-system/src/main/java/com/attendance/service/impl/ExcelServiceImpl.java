package com.attendance.service.impl;

import java.io.ByteArrayOutputStream;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import com.attendance.entity.Student;
import com.attendance.repository.StudentRepository;
import com.attendance.service.ExcelService;

@Service
public class ExcelServiceImpl
        implements ExcelService {

    private final StudentRepository
            studentRepository;

    public ExcelServiceImpl(
            StudentRepository
                    studentRepository) {

        this.studentRepository =
                studentRepository;
    }

    @Override
    public byte[] generateAttendanceReport(
            Integer batchNo)
            throws Exception {

        List<Student> students =
                studentRepository
                        .findByBatchNo(
                                batchNo);

        XSSFWorkbook workbook =
                new XSSFWorkbook();

        XSSFSheet sheet =
                workbook.createSheet(
                        "Attendance");

        Row header =
                sheet.createRow(0);

        header.createCell(0)
                .setCellValue(
                        "Roll No");

        header.createCell(1)
                .setCellValue(
                        "Name");

        header.createCell(2)
                .setCellValue(
                        "Batch");

        int rowNum = 1;

        for (Student student
                : students) {

            Row row =
                    sheet.createRow(
                            rowNum++);

            row.createCell(0)
                    .setCellValue(
                            student
                                    .getRollNo());

            row.createCell(1)
                    .setCellValue(
                            student
                                    .getName());

            row.createCell(2)
                    .setCellValue(
                            student
                                    .getBatchNo());
        }

        ByteArrayOutputStream out =
                new ByteArrayOutputStream();

        workbook.write(out);

        workbook.close();

        return out.toByteArray();
    }
}