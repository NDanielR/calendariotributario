package com.dasther.calendariotributario.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dasther.calendariotributario.model.entity.CompanyTaxObligation;

public interface CompanyTaxObligationRepository extends JpaRepository<CompanyTaxObligation,Long>{
    
}
