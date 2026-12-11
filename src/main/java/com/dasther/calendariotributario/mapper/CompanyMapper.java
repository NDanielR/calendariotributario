package com.dasther.calendariotributario.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.dasther.calendariotributario.model.dto.company.CompanyCreateDto;
import com.dasther.calendariotributario.model.dto.company.CompanyResponseDto;
import com.dasther.calendariotributario.model.dto.company.CompanyUpdateDto;
import com.dasther.calendariotributario.model.entity.City;
import com.dasther.calendariotributario.model.entity.Company;
import com.dasther.calendariotributario.model.entity.Tax;

@Mapper(componentModel = "spring", uses = PersonMapper.class)
public interface CompanyMapper {
    
    @Mapping(target = "nit", ignore = true)
    @Mapping(target = "legalRepresentative", ignore = true)
    @Mapping(target = "cities", ignore = true)
    @Mapping(target = "taxes", ignore = true)
    Company toEntity(CompanyCreateDto dto);

    @Mapping(target = "legalRepresentative", ignore = true)
    @Mapping(target = "cities", ignore = true)
    @Mapping(target = "taxes", ignore = true)
    Company toEntity(CompanyUpdateDto dto);

    @Mapping(target = "cityIds", source = "cities")
    @Mapping(target = "taxIds", source = "taxes")
    CompanyResponseDto toResponse(Company company);

    default Long mapCityToId(City city) {
        return city == null ? null : city.getId();
    }

    default Long mapTaxToId(Tax tax) {
        return tax == null ? null : tax.getId();
    }
}
