package com.dasther.calendariotributario.model.entity;

import java.time.LocalDateTime;

import com.dasther.calendariotributario.model.entity.EnumerationType.DocumentStatus;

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
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "documentos_tributarios")
@Getter
@Setter
@NoArgsConstructor
public class TaxDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "La ciudad es obligatoria")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "city_id", nullable = false)
    private City city;

    @NotBlank(message = "El nombre del documento es obligatorio")
    @Size(max = 255)
    @Column(nullable = false)
    private String name;

    @Size(max = 255)
    @Column(name = "document_number")
    private String documentNumber;

    @NotNull(message = "El año del documento es obligatorio")
    @Min(1000)
    @Max(9999)
    @Column(name = "document_year", nullable = false)
    private Integer year;

    @NotBlank(message = "La ruta del archivo es obligatoria")
    @Size(max = 1024)
    @Column(name = "file_path", nullable = false, length = 1024)
    private String filePath;

    @Setter(AccessLevel.NONE)
    @Column(name = "uploaded_at", nullable = false, updatable = false)
    private LocalDateTime uploadedAt;

    @NotNull(message = "El estado del documento es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DocumentStatus status = DocumentStatus.UPLOADED;

    @PrePersist
    private void registerUpload() {
        uploadedAt = LocalDateTime.now();
    }
}
