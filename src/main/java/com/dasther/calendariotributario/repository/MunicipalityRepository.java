package com.dasther.calendariotributario.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dasther.calendariotributario.model.entity.Municipality;

public interface MunicipalityRepository extends JpaRepository<Municipality, Long> {

    Optional<Municipality> findByDaneCode(String daneCode);

    List<Municipality> findByDepartmentIdAndActiveTrueOrderByNameAsc(
            Long departmentId);

}
