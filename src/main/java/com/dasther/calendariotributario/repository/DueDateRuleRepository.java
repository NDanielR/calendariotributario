package com.dasther.calendariotributario.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dasther.calendariotributario.model.entity.DueDateRule;

public interface DueDateRuleRepository extends JpaRepository <DueDateRule, Long>{
    
}
