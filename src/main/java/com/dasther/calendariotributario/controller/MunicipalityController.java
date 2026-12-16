package com.dasther.calendariotributario.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.dasther.calendariotributario.model.dto.divipola.MunicipalityDto;
import com.dasther.calendariotributario.service.MunicipalityService;

import java.util.List;

@RestController
@RequestMapping("/api/municipalities")
@RequiredArgsConstructor
public class MunicipalityController {

    private final MunicipalityService municipalityService;

    @GetMapping
    public ResponseEntity<List<MunicipalityDto>> findAll() {

        return ResponseEntity.ok(
                municipalityService.findAll()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<MunicipalityDto> findById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                municipalityService.findById(id)
        );
    }

    @GetMapping("/dane/{code}")
    public ResponseEntity<MunicipalityDto> findByDaneCode(
            @PathVariable String code) {

        return ResponseEntity.ok(
                municipalityService.findByDaneCode(code)
        );
    }

    @GetMapping("/department/{id}")
    public ResponseEntity<List<MunicipalityDto>> findByDepartment(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                municipalityService.findByDepartmentId(id)
        );
    }
}