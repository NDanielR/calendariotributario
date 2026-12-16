package com.dasther.calendariotributario.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dasther.calendariotributario.exception.department.DepartmentNotFoundException;
import com.dasther.calendariotributario.exception.municipality.MunicipalityInvalidCodeException;
import com.dasther.calendariotributario.exception.municipality.MunicipalityNotFoundException;
import com.dasther.calendariotributario.mapper.MunicipalityMapper;
import com.dasther.calendariotributario.model.dto.divipola.MunicipalityDto;
import com.dasther.calendariotributario.repository.DepartmentRepository;
import com.dasther.calendariotributario.repository.MunicipalityRepository;
import com.dasther.calendariotributario.service.MunicipalityService;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MunicipalityServiceImpl implements MunicipalityService {

    private final MunicipalityRepository municipalityRepository;
    private final DepartmentRepository departmentRepository;
    private final MunicipalityMapper municipalityMapper;

    @Override
    public List<MunicipalityDto> findAll() {

        return municipalityRepository.findAll()
                .stream()
                .map(municipalityMapper::toDto)
                .toList();
    }

    @Override
    public MunicipalityDto findById(Long id) {

        return municipalityRepository.findById(id)
                .map(municipalityMapper::toDto)
                .orElseThrow(MunicipalityNotFoundException :: new);
    }

    @Override
    public MunicipalityDto findByDaneCode(String daneCode) {

        if (daneCode == null || !daneCode.matches("\\d{5}")) {
            throw new MunicipalityInvalidCodeException();
        }
        
        return municipalityRepository.findByDaneCode(daneCode)
                .map(municipalityMapper :: toDto)
                .orElseThrow(MunicipalityNotFoundException :: new);
    }

    @Override
    public List<MunicipalityDto> findByDepartmentId(Long departmentId) {

        if (!departmentRepository.existsById(departmentId)) {
            throw new DepartmentNotFoundException();
        }

        return municipalityRepository
                .findByDepartmentIdAndActiveTrueOrderByNameAsc(departmentId)
                .stream()
                .map(municipalityMapper :: toDto)
                .toList();
    }
}