package br.com.incidentes.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;

@Entity
@Table(name = "audit_events")
public class AuditEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long incidentId;
    private String actorEmail;
    private String action;
    private String details;
    private OffsetDateTime occurredAt;

    protected AuditEvent() {
    }

    public AuditEvent(Long incidentId, String actorEmail, String action, String details) {
        this.incidentId = incidentId;
        this.actorEmail = actorEmail;
        this.action = action;
        this.details = details;
        this.occurredAt = OffsetDateTime.now();
    }

    public Long getId() { return id; }
    public Long getIncidentId() { return incidentId; }
    public String getActorEmail() { return actorEmail; }
    public String getAction() { return action; }
    public String getDetails() { return details; }
    public OffsetDateTime getOccurredAt() { return occurredAt; }
}
