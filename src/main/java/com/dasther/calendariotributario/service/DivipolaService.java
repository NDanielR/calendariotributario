package com.dasther.calendariotributario.service;

import java.util.List;

import com.dasther.calendariotributario.model.dto.divipola.DivipolaDto;

public interface DivipolaService {

    void synchronize(List<DivipolaDto> locations);

}