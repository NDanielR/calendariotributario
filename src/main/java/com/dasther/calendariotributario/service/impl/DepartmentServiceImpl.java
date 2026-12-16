package com.dasther.calendariotributario.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dasther.calendariotributario.exception.department.DepartmentInvalidCodeException;
import com.dasther.calendariotributario.exception.department.DepartmentNotFoundException;
import com.dasther.calendariotributario.mapper.DepartmentMapper;
import com.dasther.calendariotributario.model.dto.divipola.DepartmentDto;
import com.dasther.calendariotributario.repository.DepartmentRepository;
import com.dasther.calendariotributario.service.DepartmentService;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    @Override
    public List<DepartmentDto> findAll() {

        return departmentRepository
                .findAllByActiveTrueOrderByNameAsc()
                .stream()
                .map(departmentMapper::toDto)
                .toList();
    }

    @Override
    public DepartmentDto findById(Long id) {
        return departmentRepository.findById(id)
                .map(departmentMapper::toDto)
                .orElseThrow(DepartmentNotFoundException :: new);
    }

    @Override
    public DepartmentDto findByDaneCode(String daneCode) {

        if (daneCode == null || !daneCode.matches("\\d{2}")) {
            throw new DepartmentInvalidCodeException();
        }

        return departmentRepository.findByDaneCode(daneCode)
                .map(departmentMapper :: toDto)
                .orElseThrow(DepartmentNotFoundException :: new);
       
    }
}
