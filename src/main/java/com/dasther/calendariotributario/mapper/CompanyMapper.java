package com.dasther.calendariotributario.mapper;

import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.dasther.calendariotributario.model.dto.company.CompanyCreateDto;
import com.dasther.calendariotributario.model.dto.company.CompanyResponseDto;
import com.dasther.calendariotributario.model.dto.company.CompanyUpdateDto;
import com.dasther.calendariotributario.model.entity.Company;

@Mapper(componentModel = "spring", 
        uses = PersonMapper.class, 
        injectionStrategy = InjectionStrategy.CONSTRUCTOR)
        
public interface CompanyMapper {
    
    @Mapping(target = "legalRepresentative", ignore = true)
    Company toEntity(CompanyCreateDto dto);

    @Mapping(target = "nit", ignore = true)
    @Mapping(target = "legalRepresentative", ignore = true)
    void updateEntity(CompanyUpdateDto dto, @MappingTarget Company company);

    CompanyResponseDto toResponse(Company company);
}
