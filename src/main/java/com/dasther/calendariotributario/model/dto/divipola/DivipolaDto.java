package com.dasther.calendariotributario.model.dto.divipola;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DivipolaDto(

    @JsonProperty("cod_dpto")
    String departmentCode,

    @JsonProperty("dpto")
    String departmentName,

    @JsonProperty("cod_mpio")
    String municipalityCode,

    @JsonProperty("nom_mpio")
    String municipalityName
) {
}
