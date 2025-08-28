package com.virtual.util;

import com.virtual.entity.Faculty;

import org.apache.commons.csv.*;

import java.io.*;
import java.nio.file.*;
import java.util.List;


public class CSVConverterUtil {
    public static void converter(String department, List<Faculty> faculties) throws IOException {
        Path path= Paths.get("reports",department+"_reports.csv");
        Files.createDirectories(path.getParent());
        try (BufferedWriter writer = Files.newBufferedWriter(path);
             CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT
                     .withHeader("ID", "Name", "Department","Salary"))) {

            for (Faculty faculty : faculties) {
                csvPrinter.printRecord(faculty.getId(),faculty.getName(),faculty.getDepartment(),faculty.getSalary());
            }
        }
    }
}