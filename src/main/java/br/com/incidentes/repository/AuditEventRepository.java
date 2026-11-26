package br.com.incidentes.repository;

import br.com.incidentes.domain.AuditEvent;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditEventRepository extends JpaRepository<AuditEvent, Long> {
    List<AuditEvent> findByIncidentIdOrderByOccurredAtAsc(Long incidentId);
}
