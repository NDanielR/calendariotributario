package com.dasther.calendariotributario.service;

import java.util.List;

import com.dasther.calendariotributario.model.dto.company.CompanyCreateDto;
import com.dasther.calendariotributario.model.dto.company.CompanyResponseDto;
import com.dasther.calendariotributario.model.dto.company.CompanyUpdateDto;

public interface CompanyService {
    
    List<CompanyResponseDto> getAll();

    CompanyResponseDto getById(String nit);

    CompanyResponseDto create(CompanyCreateDto dto);

    CompanyResponseDto update(CompanyUpdateDto dto);

    void delete(String nit);
}
