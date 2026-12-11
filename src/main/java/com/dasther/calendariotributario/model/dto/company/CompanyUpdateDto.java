package com.dasther.calendariotributario.model.dto.company;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CompanyUpdateDto(

    @NotBlank
    @Pattern(regexp = "[0-9]{9}", message = "El NIT debe tener exactamente 9 dígitos")
    String nit,

    @NotBlank 
    @Size(max = 255) 
    String nameCompany,

    @NotNull 
    @Positive 
    Long legalRepresentativeId,

    @NotNull 
    List<@NotNull @Positive Long> cityIds,

    @NotNull 
    List<@NotNull @Positive Long> taxIds) {
}