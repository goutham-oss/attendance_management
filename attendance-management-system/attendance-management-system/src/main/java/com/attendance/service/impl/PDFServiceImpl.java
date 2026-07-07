package com.attendance.service.impl;

import java.io.ByteArrayOutputStream;
import java.util.List;

import org.springframework.stereotype.Service;

import com.attendance.entity.Student;
import com.attendance.repository.StudentRepository;
import com.attendance.service.PDFService;
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

@Service
public class PDFServiceImpl
        implements PDFService {

    private final StudentRepository
            studentRepository;

    public PDFServiceImpl(
            StudentRepository
                    studentRepository) {

        this.studentRepository =
                studentRepository;
    }

    @Override
    public byte[] generateAttendancePdf(
            Integer batchNo)
            throws Exception {

        List<Student> students =
                studentRepository
                        .findByBatchNo(batchNo);

        Document document =
                new Document();

        ByteArrayOutputStream out =
                new ByteArrayOutputStream();

        PdfWriter.getInstance(
                document,
                out);

        document.open();

        document.add(
                new Paragraph(
                        "Attendance Report"));

        document.add(
                new Paragraph(
                        "Batch No : "
                                + batchNo));

        document.add(
                new Paragraph(" "));

        PdfPTable table =
                new PdfPTable(3);

        PdfPCell c1 =
                new PdfPCell();

        c1.setPhrase(
                new Paragraph(
                        "Roll No"));

        table.addCell(c1);

        PdfPCell c2 =
                new PdfPCell();

        c2.setPhrase(
                new Paragraph(
                        "Name"));

        table.addCell(c2);

        PdfPCell c3 =
                new PdfPCell();

        c3.setPhrase(
                new Paragraph(
                        "Batch"));

        table.addCell(c3);

        for(Student student
                : students) {

            table.addCell(
                    student.getRollNo());

            table.addCell(
                    student.getName());

            table.addCell(
                    String.valueOf(
                            student.getBatchNo()));
        }

        document.add(table);

        document.close();

        return out.toByteArray();
    }
}