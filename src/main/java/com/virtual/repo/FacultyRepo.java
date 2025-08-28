package com.virtual.repo;

import com.virtual.entity.Faculty;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FacultyRepo extends JpaRepository<Faculty,Long> {
    List<Faculty> findByDepartment(String department);
}
