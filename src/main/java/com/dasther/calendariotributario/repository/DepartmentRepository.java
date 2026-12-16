package com.dasther.calendariotributario.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dasther.calendariotributario.model.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    Optional<Department> findByDaneCode(String daneCode);

    List<Department> findAllByActiveTrueOrderByNameAsc();
}
