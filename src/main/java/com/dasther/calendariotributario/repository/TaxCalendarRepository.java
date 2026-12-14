package com.dasther.calendariotributario.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dasther.calendariotributario.model.entity.TaxCalendar;

public interface TaxCalendarRepository extends JpaRepository<TaxCalendar,Long>{
    
}
