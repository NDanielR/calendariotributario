package com.dasther.calendariotributario.model.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import com.dasther.calendariotributario.model.entity.EnumerationType.RuleType;
import com.dasther.calendariotributario.model.entity.EnumerationType.ObligationType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "reglas_vencimiento")
@Getter
@Setter
@NoArgsConstructor
public class DueDateRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tax_calendar_id", nullable = false)
    private TaxCalendar taxCalendar;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tax_document_id")
    private TaxDocument taxDocument;

    @NotNull
    @Min(1000)
    @Max(9999)
    @Column(name = "tax_year", nullable = false)
    private Integer taxYear;

    @NotNull
    @Min(1)
    @Max(12)
    @Column(name = "tax_period", nullable = false)
    private Integer period;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "rule_type", nullable = false)
    private RuleType ruleType;

    @Column(name = "nit_from", length = 2)
    private String nitFrom;

    @Column(name = "nit_to", length = 2)
    private String nitTo;

    @NotNull
    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "obligation_type", nullable = false)
    private ObligationType obligationType;

    @Min(1)
    private Integer installment;

    @Min(1)
    @Column(name = "source_page")
    private Integer sourcePage;

    @Column(length = 2000)
    private String observation;

    @JsonIgnore
    @AssertTrue(message = "El rango de terminaciones del NIT no corresponde al tipo de regla")
    public boolean isNitRangeValid() {
        if (ruleType == null) {
            return true;
        }
        if (ruleType == RuleType.ALL) {
            return nitFrom == null && nitTo == null;
        }
        String pattern = ruleType == RuleType.LAST_DIGIT ? "[0-9]" : "[0-9]{2}";
        return nitFrom != null && nitTo != null
                && nitFrom.matches(pattern) && nitTo.matches(pattern)
                && nitFrom.compareTo(nitTo) <= 0;
    }
}
