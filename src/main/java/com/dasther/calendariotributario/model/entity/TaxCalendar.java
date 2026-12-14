package com.dasther.calendariotributario.model.entity;

import com.dasther.calendariotributario.model.entity.EnumerationType.CalendarStatus;
import com.dasther.calendariotributario.model.entity.EnumerationType.Periodicity;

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
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "calendarios_tributarios", 
        uniqueConstraints = @UniqueConstraint(
            columnNames = { "city_tax_id", 
                            "calendar_year", 
                            "periodicity" }))
@Getter
@Setter
@NoArgsConstructor
public class TaxCalendar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "city_tax_id", nullable = false)
    private CityTax cityTax;

    @NotNull
    @Min(1000)
    @Max(9999)
    @Column(name = "calendar_year", nullable = false)
    private Integer year;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "periodicity", nullable = false)
    private Periodicity periodicity;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private CalendarStatus status = CalendarStatus.DRAFT;
}
