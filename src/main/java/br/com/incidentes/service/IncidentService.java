package br.com.incidentes.service;

import br.com.incidentes.domain.AuditEvent;
import br.com.incidentes.domain.Incident;
import br.com.incidentes.domain.IncidentStatus;
import br.com.incidentes.domain.Priority;
import br.com.incidentes.exception.ApiException;
import br.com.incidentes.repository.AppUserRepository;
import br.com.incidentes.repository.AuditEventRepository;
import br.com.incidentes.repository.IncidentRepository;
import br.com.incidentes.web.IncidentDtos.AssignIncidentRequest;
import br.com.incidentes.web.IncidentDtos.ChangeStatusRequest;
import br.com.incidentes.web.IncidentDtos.CreateIncidentRequest;
import br.com.incidentes.web.IncidentDtos.IncidentResponse;
import java.time.OffsetDateTime;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class IncidentService {
    private final IncidentRepository incidentRepository;
    private final AuditEventRepository auditEventRepository;
    private final AppUserRepository userRepository;

    public IncidentService(IncidentRepository incidentRepository,
                           AuditEventRepository auditEventRepository,
                           AppUserRepository userRepository) {
        this.incidentRepository = incidentRepository;
        this.auditEventRepository = auditEventRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public IncidentResponse create(CreateIncidentRequest request, String actorEmail) {
        Priority priority = request.priority();
        Incident incident = new Incident(request.title(), request.description(), priority,
                actorEmail, OffsetDateTime.now().plusHours(priority.slaHours()));
        Incident saved = incidentRepository.save(incident);
        auditEventRepository.save(new AuditEvent(saved.getId(), actorEmail, "CREATED",
                "Incidente aberto com prioridade " + priority));
        return IncidentResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public List<IncidentResponse> list() {
        return incidentRepository.findAllByOrderByCreatedAtDesc().stream()
                .map(IncidentResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public Incident getEntity(Long id) {
        return incidentRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Incidente não encontrado"));
    }

    @Transactional(readOnly = true)
    public IncidentResponse get(Long id) {
        return IncidentResponse.from(getEntity(id));
    }

    @Transactional
    public IncidentResponse assign(Long id, AssignIncidentRequest request, String actorEmail) {
        Incident incident = getEntity(id);
        userRepository.findByEmailIgnoreCase(request.assigneeEmail())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Analista não encontrado"));
        incident.assignTo(request.assigneeEmail());
        auditEventRepository.save(new AuditEvent(id, actorEmail, "ASSIGNED",
                "Responsável definido como " + request.assigneeEmail()));
        return IncidentResponse.from(incidentRepository.save(incident));
    }

    @Transactional
    public IncidentResponse changeStatus(Long id, ChangeStatusRequest request, String actorEmail) {
        Incident incident = getEntity(id);
        incident.changeStatus(request.status());
        auditEventRepository.save(new AuditEvent(id, actorEmail, "STATUS_CHANGED",
                "Novo status: " + request.status()));
        return IncidentResponse.from(incidentRepository.save(incident));
    }

    @Transactional
    public void addComment(Long id, String comment, String actorEmail) {
        getEntity(id);
        if (comment == null || comment.isBlank()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Comentário não pode ser vazio");
        }
        auditEventRepository.save(new AuditEvent(id, actorEmail, "COMMENTED", comment));
    }

    @Transactional(readOnly = true)
    public List<AuditEvent> audit(Long id) {
        getEntity(id);
        return auditEventRepository.findByIncidentIdOrderByOccurredAtAsc(id);
    }
}
