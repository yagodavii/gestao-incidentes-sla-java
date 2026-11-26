package br.com.incidentes.service;

import br.com.incidentes.domain.AuditEvent;
import br.com.incidentes.domain.Incident;
import br.com.incidentes.domain.IncidentStatus;
import br.com.incidentes.repository.AuditEventRepository;
import br.com.incidentes.repository.IncidentRepository;
import java.time.OffsetDateTime;
import java.util.List;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SlaEscalationService {
    private final IncidentRepository incidentRepository;
    private final AuditEventRepository auditEventRepository;

    public SlaEscalationService(IncidentRepository incidentRepository,
                                AuditEventRepository auditEventRepository) {
        this.incidentRepository = incidentRepository;
        this.auditEventRepository = auditEventRepository;
    }

    @Scheduled(fixedDelayString = "${app.sla.check-interval-ms:60000}")
    @Transactional
    public void escalateOverdueIncidents() {
        List<Incident> overdue = incidentRepository.findByStatusInAndDueAtBefore(
                List.of(IncidentStatus.OPEN, IncidentStatus.IN_PROGRESS), OffsetDateTime.now());
        overdue.forEach(incident -> {
            if (!incident.isSlaBreached()) {
                incident.escalate();
                incident.markSlaBreached();
                auditEventRepository.save(new AuditEvent(incident.getId(), "system", "SLA_BREACHED",
                        "Prioridade escalada automaticamente para " + incident.getPriority()));
            }
        });
    }
}
