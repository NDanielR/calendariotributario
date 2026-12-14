package com.dasther.calendariotributario.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dasther.calendariotributario.model.entity.CompanyDeadline;

public interface CompanyDeadlineRepository extends JpaRepository <CompanyDeadline, Long>{
    
}
