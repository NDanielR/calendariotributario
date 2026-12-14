package com.dasther.calendariotributario.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Empresas")
@Getter
@Setter
@NoArgsConstructor
public class Company {

    @Id
    @NotBlank
    @Pattern(regexp = "[0-9]{9}", message = "El NIT debe tener exactamente 9 dígitos")
    @Column(name = "nit", nullable = false, updatable = false, length = 9)
    private String nit;

    @NotBlank
    @Column(name = "name_company", nullable = false)
    private String nameCompany;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "legal_representative_id", nullable = false)
    private Person legalRepresentative;

}
