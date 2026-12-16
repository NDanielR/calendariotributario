package com.dasther.calendariotributario.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dasther.calendariotributario.model.dto.divipola.DepartmentDto;
import com.dasther.calendariotributario.service.DepartmentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {
    
     private final DepartmentService departmentService;

    @GetMapping
    public ResponseEntity<List<DepartmentDto>> findAll() {

        return ResponseEntity.ok(
                departmentService.findAll()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentDto> findById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                departmentService.findById(id)
        );
    }

    @GetMapping("/dane/{code}")
    public ResponseEntity<DepartmentDto> findByDaneCode(
            @PathVariable String code) {

        return ResponseEntity.ok(
                departmentService.findByDaneCode(code)
        );
    }
}
