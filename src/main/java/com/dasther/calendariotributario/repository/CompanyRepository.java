package com.dasther.calendariotributario.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dasther.calendariotributario.model.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, String> {

    
}