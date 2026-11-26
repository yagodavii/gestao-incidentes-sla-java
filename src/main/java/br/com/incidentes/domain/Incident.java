package br.com.incidentes.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import java.time.OffsetDateTime;

@Entity
@Table(name = "incidents")
public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String requesterEmail;
    private String assigneeEmail;
    private OffsetDateTime dueAt;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
    private boolean slaBreached;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    @Enumerated(EnumType.STRING)
    private IncidentStatus status;

    @Version
    private Long version;

    protected Incident() {
    }

    public Incident(String title, String description, Priority priority, String requesterEmail,
                    OffsetDateTime dueAt) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.requesterEmail = requesterEmail;
        this.dueAt = dueAt;
        this.status = IncidentStatus.OPEN;
    }

    @PrePersist
    void onCreate() {
        createdAt = OffsetDateTime.now();
        updatedAt = createdAt;
    }

    @PreUpdate
    void onUpdate() {
        updatedAt = OffsetDateTime.now();
    }

    public void assignTo(String assigneeEmail) {
        if (status == IncidentStatus.RESOLVED || status == IncidentStatus.CLOSED) {
            throw new IllegalStateException("Incidente resolvido ou encerrado não pode receber novo responsável");
        }
        this.assigneeEmail = assigneeEmail;
        if (status == IncidentStatus.OPEN) {
            status = IncidentStatus.IN_PROGRESS;
        }
    }

    public void changeStatus(IncidentStatus nextStatus) {
        if (nextStatus == null) {
            throw new IllegalArgumentException("Novo status é obrigatório");
        }
        if (status == IncidentStatus.CLOSED) {
            throw new IllegalStateException("Incidente encerrado não pode mudar de status");
        }
        if (status == IncidentStatus.OPEN && nextStatus != IncidentStatus.IN_PROGRESS) {
            throw new IllegalStateException("Incidente aberto precisa ser iniciado antes de avançar");
        }
        if (status == IncidentStatus.IN_PROGRESS && nextStatus != IncidentStatus.RESOLVED) {
            throw new IllegalStateException("Incidente em atendimento precisa ser resolvido antes de ser encerrado");
        }
        if (status == IncidentStatus.RESOLVED && nextStatus != IncidentStatus.CLOSED) {
            throw new IllegalStateException("Incidente resolvido deve ser encerrado");
        }
        this.status = nextStatus;
    }

    public void escalate() {
        if (priority == Priority.LOW) priority = Priority.MEDIUM;
        else if (priority == Priority.MEDIUM) priority = Priority.HIGH;
        else if (priority == Priority.HIGH) priority = Priority.CRITICAL;
    }

    public void markSlaBreached() {
        this.slaBreached = true;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getRequesterEmail() { return requesterEmail; }
    public String getAssigneeEmail() { return assigneeEmail; }
    public OffsetDateTime getDueAt() { return dueAt; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public Priority getPriority() { return priority; }
    public IncidentStatus getStatus() { return status; }
    public Long getVersion() { return version; }
    public boolean isSlaBreached() { return slaBreached; }
}
