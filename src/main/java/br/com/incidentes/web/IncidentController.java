package br.com.incidentes.web;

import br.com.incidentes.domain.AuditEvent;
import br.com.incidentes.service.IncidentService;
import br.com.incidentes.web.IncidentDtos.AuditResponse;
import br.com.incidentes.web.IncidentDtos.AssignIncidentRequest;
import br.com.incidentes.web.IncidentDtos.ChangeStatusRequest;
import br.com.incidentes.web.IncidentDtos.CommentRequest;
import br.com.incidentes.web.IncidentDtos.CreateIncidentRequest;
import br.com.incidentes.web.IncidentDtos.IncidentResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import java.net.URI;
import java.security.Principal;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/incidents")
@SecurityRequirement(name = "bearerAuth")
public class IncidentController {
    private final IncidentService incidentService;

    public IncidentController(IncidentService incidentService) {
        this.incidentService = incidentService;
    }

    @PostMapping
    public ResponseEntity<IncidentResponse> create(@Valid @RequestBody CreateIncidentRequest request,
                                                   Principal principal) {
        IncidentResponse response = incidentService.create(request, principal.getName());
        return ResponseEntity.created(URI.create("/api/incidents/" + response.id())).body(response);
    }

    @GetMapping
    public List<IncidentResponse> list() {
        return incidentService.list();
    }

    @GetMapping("/{id}")
    public IncidentResponse get(@PathVariable Long id) {
        return incidentService.get(id);
    }

    @PatchMapping("/{id}/assignee")
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    public IncidentResponse assign(@PathVariable Long id, @Valid @RequestBody AssignIncidentRequest request,
                                   Principal principal) {
        return incidentService.assign(id, request, principal.getName());
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    public IncidentResponse changeStatus(@PathVariable Long id,
                                         @Valid @RequestBody ChangeStatusRequest request,
                                         Principal principal) {
        return incidentService.changeStatus(id, request, principal.getName());
    }

    @PostMapping("/{id}/comments")
    public ResponseEntity<Void> comment(@PathVariable Long id, @Valid @RequestBody CommentRequest request,
                                        Principal principal) {
        incidentService.addComment(id, request.comment(), principal.getName());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/audit")
    public List<AuditResponse> audit(@PathVariable Long id) {
        return incidentService.audit(id).stream().map(AuditResponse::from).toList();
    }
}
