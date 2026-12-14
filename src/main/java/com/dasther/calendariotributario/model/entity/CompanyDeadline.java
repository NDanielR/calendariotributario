package com.dasther.calendariotributario.model.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import com.dasther.calendariotributario.model.entity.EnumerationType.DeadlineStatus;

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
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "vencimientos_empresa", 
        uniqueConstraints = @UniqueConstraint(
            columnNames = { "obligation_id",
                            "due_date_rule_id" }))
                            
@Getter
@Setter
@NoArgsConstructor
public class CompanyDeadline {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "obligation_id", nullable = false)
    private CompanyTaxObligation companyTaxObligation;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "due_date_rule_id", nullable = false)
    private DueDateRule dueDateRule;

    @NotNull
    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private DeadlineStatus status = DeadlineStatus.PENDING;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    @Column(length = 2000)
    private String observation;

    @JsonIgnore
    @AssertTrue(message = "Solo los vencimientos cumplidos deben tener fecha de cumplimiento")
    public boolean isCompletionValid() {
        return (status == DeadlineStatus.COMPLETED) == (completedAt != null);
    }
}
