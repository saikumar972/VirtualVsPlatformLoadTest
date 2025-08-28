package com.virtual.service;

import com.virtual.entity.Faculty;
import com.virtual.repo.FacultyRepo;
import com.virtual.util.CSVConverterUtil;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.*;

@Service
@Log4j2
public class FacultyService {
    @Autowired
    FacultyRepo facultyRepo;

    Executor executor= Executors.newFixedThreadPool(5);

    Executor virtualExecutor=Executors.newVirtualThreadPerTaskExecutor();

    public List<Faculty> addFaculties(List<Faculty> faculties) {
        try {
            List<CompletableFuture<Faculty>> futures = faculties.stream()
                    .map(faculty -> CompletableFuture.supplyAsync(() -> addFaculty(faculty), executor))
                    .toList();

            // Wait for all futures and collect results
            return futures.stream()
                    .map(CompletableFuture::join)
                    .toList();
        } catch (Exception e) {
            throw new RuntimeException("add failed", e);
        }
    }

    public Faculty addFaculty(Faculty faculty){
        return facultyRepo.save(faculty);
    }

    public void findFacultyByDepartment(String department){
        log.info("Getting reports for department {} from thread: {}",department,Thread.currentThread());
        List<Faculty> faculties= facultyRepo.findByDepartment(department);
        try {
            CSVConverterUtil.converter("simple_" + department, faculties);
        } catch (Exception e) {
            log.error("Error writing report for department: {}", department, e);
        }
    }

    public void findFacultyByDepartmentExecutor(String department){
        executor.execute(()->{
            try {
                log.info("Getting reports for department {} from executor thread: {}",department,Thread.currentThread());
                List<Faculty> faculties= facultyRepo.findByDepartment(department);
                CSVConverterUtil.converter("platform_" + department, faculties);
            } catch (Exception e) {
                log.error("Error writing report for department: {}", department, e);
            }
        });
    }

    public void findFacultyByDepartmentVirtual(String department){
        virtualExecutor.execute(()->{
            try {
                log.info("Getting reports for department {} from virtual thread: {}",department,Thread.currentThread());
                List<Faculty> faculties= facultyRepo.findByDepartment(department);
                CSVConverterUtil.converter("virtual_" + department, faculties);
            } catch (Exception e) {
                log.error("Error writing report for department: {}", department, e);
            }
        });
    }
}
