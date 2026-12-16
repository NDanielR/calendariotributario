package com.dasther.calendariotributario.model.dto.divipola;

public record MunicipalityDto(

    Long id,
    String daneCode,
    String name,
    Long departmentId,
    String departmentName,
    boolean active

) {}
