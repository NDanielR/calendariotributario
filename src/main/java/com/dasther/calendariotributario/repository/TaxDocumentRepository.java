package com.dasther.calendariotributario.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dasther.calendariotributario.model.entity.TaxDocument;

public interface TaxDocumentRepository extends JpaRepository<TaxDocument, Long> {
    
}
