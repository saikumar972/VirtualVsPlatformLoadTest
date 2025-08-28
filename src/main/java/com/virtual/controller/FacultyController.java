package com.virtual.controller;

import com.virtual.entity.Faculty;
import com.virtual.service.FacultyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/faculty")
public class FacultyController {
    @Autowired
    FacultyService facultyService;

    @PostMapping("/add")
    public ResponseEntity<List<Faculty>> addStaff(@RequestBody List<Faculty> faculties){
        List<Faculty> faculties1=facultyService.addFaculties(faculties);
        return ResponseEntity.status(HttpStatus.CREATED).body(faculties1);
    }

    @GetMapping("/v1/{department}")
    public ResponseEntity<String> getFacultyByDepartment(@PathVariable String department){
         facultyService.findFacultyByDepartment(department);
         return ResponseEntity.ok("fetched successfully");
    }

    @GetMapping("/v2/{department}")
    public ResponseEntity<String> getFacultyByDepartmentExecutor(@PathVariable String department){
        facultyService.findFacultyByDepartmentExecutor(department);
        return ResponseEntity.ok("fetched successfully");
    }

    @GetMapping("/v3/{department}")
    public ResponseEntity<String> getFacultyByDepartmentVirtual(@PathVariable String department){
        facultyService.findFacultyByDepartmentVirtual(department);
        return ResponseEntity.ok("fetched successfully");
    }
}
