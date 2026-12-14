package com.dasther.calendariotributario.model.entity;

import java.time.LocalDate;

import com.dasther.calendariotributario.model.entity.EnumerationType.Periodicity;
import com.fasterxml.jackson.annotation.JsonIgnore;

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
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Obligaciones_empresa",
        uniqueConstraints = @UniqueConstraint(
            columnNames = { "company_nit",
                            "city_tax_id",
                            "valid_from" }))
@Getter
@Setter
@NoArgsConstructor
public class CompanyTaxObligation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "La empresa es obligatoria")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_nit", nullable = false)
    private Company company;

    @NotNull(message = "El impuesto municipal es obligatorio")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "city_tax_id", nullable = false)
    private CityTax cityTax;

    @NotNull(message = "La periodicidad es obligatoria")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Periodicity periodicity;

    @NotNull(message = "La fecha de inicio es obligatoria")
    @Column(name = "valid_from", nullable = false)
    private LocalDate validFrom;

    @Column(name = "valid_until")
    private LocalDate validUntil;

    @NotNull(message = "El estado es obligatorio")
    @Column(nullable = false)
    private Boolean active = true;

    @JsonIgnore
    @AssertTrue(message = "La fecha de fin no puede ser anterior a la fecha de inicio")
    public boolean isValidityRangeValid() {
        return validFrom == null || validUntil == null || !validUntil.isBefore(validFrom);
    }
}
