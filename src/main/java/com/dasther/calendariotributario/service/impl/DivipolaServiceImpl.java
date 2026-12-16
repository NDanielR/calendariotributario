package com.dasther.calendariotributario.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.dasther.calendariotributario.exception.divipola.DivipolaEmptyDataException;
import com.dasther.calendariotributario.exception.divipola.DivipolaInvalidDataException;
import com.dasther.calendariotributario.exception.divipola.DivipolaSynchronizationException;
import com.dasther.calendariotributario.model.dto.divipola.DivipolaDto;
import com.dasther.calendariotributario.model.entity.Department;
import com.dasther.calendariotributario.model.entity.Municipality;
import com.dasther.calendariotributario.repository.DepartmentRepository;
import com.dasther.calendariotributario.repository.MunicipalityRepository;
import com.dasther.calendariotributario.service.DivipolaService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DivipolaServiceImpl implements DivipolaService {

    private final DepartmentRepository departmentRepository;

    private final MunicipalityRepository municipalityRepository;

    @Override
    @Transactional
    public void synchronize(List<DivipolaDto> locations) {

        if (locations == null || locations.isEmpty()) {
            throw new DivipolaEmptyDataException();
        }

        locations.forEach(this :: validateLocation);

        try {
            Map<String, Department> departments = new HashMap<>();

            departmentRepository.findAll().forEach(
                    department -> departments.put(
                            department.getDaneCode(),
                            department));
            
            Map<String, Municipality> municipalities = new HashMap<>();
            municipalityRepository.findAll().forEach(
                    municipality -> municipalities.put(
                            municipality.getDaneCode(),
                            municipality));

            for(DivipolaDto dto : locations){

                Department department = departments.computeIfAbsent(
                    dto.departmentCode(),
                    code -> Department.builder()
                                .daneCode(code)
                                .build());
                
                department.setName(dto.departmentName());
                department.setActive(true);
            }

            departmentRepository.saveAllAndFlush(departments.values());

            for(DivipolaDto dto : locations){

                Department department = departments.get(dto.departmentCode());

                Municipality municipality = 
                                municipalities.computeIfAbsent(
                                    dto.municipalityCode(),
                                    code -> Municipality.builder()
                                            .daneCode(code)
                                            .build());
                
                municipality.setName(dto.municipalityName());
                municipality.setDepartment(department);
                municipality.setActive(true);
            }

            municipalityRepository.saveAllAndFlush(municipalities.values());

        } catch (DataAccessException ex) {
            throw new DivipolaSynchronizationException(ex);
        }
    }

    private void validateLocation(DivipolaDto dto) {

        if (dto == null) {
            throw new DivipolaInvalidDataException(
                "Se recibio un registro Divipola nulo");
        }

         if (dto.departmentCode() == null || !dto.departmentCode().matches("\\d{2}")) {
            throw new DivipolaInvalidDataException(
                "Código DANE de departamento inválido");
        }

        if (dto.municipalityCode() == null || !dto.municipalityCode().matches("\\d{5}")) {
            throw new DivipolaInvalidDataException(
                "Código DANE de municipio inválido");
        }

        if (!dto.municipalityCode().startsWith(dto.departmentCode())) {
            throw new DivipolaInvalidDataException(
                "El municipio no corresponde al departamento");
        }

        if (dto.departmentName() == null
                || dto.departmentName().isBlank()
                || dto.departmentName().length() > 100) {
            throw new DivipolaInvalidDataException(
                "Nombre del departamento inválido");
        }

        if (dto.municipalityName() == null
                || dto.municipalityName().isBlank()
                || dto.municipalityName().length() > 150) {
            throw new DivipolaInvalidDataException(
                "Nombre del municipio inválido");
        }
    }
}
