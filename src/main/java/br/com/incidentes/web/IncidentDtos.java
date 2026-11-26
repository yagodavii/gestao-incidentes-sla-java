package br.com.incidentes.web;

import br.com.incidentes.domain.AuditEvent;
import br.com.incidentes.domain.Incident;
import br.com.incidentes.domain.IncidentStatus;
import br.com.incidentes.domain.Priority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.OffsetDateTime;

public final class IncidentDtos {
    private IncidentDtos() { }

    public record CreateIncidentRequest(
            @NotBlank String title,
            @NotBlank String description,
            @NotNull Priority priority) { }

    public record AssignIncidentRequest(@NotBlank String assigneeEmail) { }

    public record ChangeStatusRequest(@NotNull IncidentStatus status) { }

    public record CommentRequest(@NotBlank String comment) { }

    public record IncidentResponse(Long id, String title, String description, Priority priority,
                                   IncidentStatus status, String requesterEmail, String assigneeEmail,
                                   OffsetDateTime dueAt, OffsetDateTime createdAt, boolean slaBreached) {
        public static IncidentResponse from(Incident incident) {
            return new IncidentResponse(incident.getId(), incident.getTitle(), incident.getDescription(),
                    incident.getPriority(), incident.getStatus(), incident.getRequesterEmail(),
                    incident.getAssigneeEmail(), incident.getDueAt(), incident.getCreatedAt(),
                    incident.isSlaBreached());
        }
    }

    public record AuditResponse(Long id, Long incidentId, String actorEmail, String action,
                                String details, OffsetDateTime occurredAt) {
        public static AuditResponse from(AuditEvent event) {
            return new AuditResponse(event.getId(), event.getIncidentId(), event.getActorEmail(),
                    event.getAction(), event.getDetails(), event.getOccurredAt());
        }
    }
}
