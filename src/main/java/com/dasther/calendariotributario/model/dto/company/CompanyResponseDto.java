package com.dasther.calendariotributario.model.dto.company;

import com.dasther.calendariotributario.model.dto.person.PersonResponseDto;

public record CompanyResponseDto(

    String nit,
    String nameCompany,
    PersonResponseDto legalRepresentative) {
}