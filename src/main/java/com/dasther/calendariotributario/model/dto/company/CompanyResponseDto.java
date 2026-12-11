package com.dasther.calendariotributario.model.dto.company;

import java.util.List;

import com.dasther.calendariotributario.model.dto.person.PersonResponseDto;

public record CompanyResponseDto(

    String nit,
    String nameCompany,
    PersonResponseDto legalRepresentative,
    List<Long> cityIds,
    List<Long> taxIds) {
}