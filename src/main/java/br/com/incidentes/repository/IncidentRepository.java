package br.com.incidentes.repository;

import br.com.incidentes.domain.Incident;
import br.com.incidentes.domain.IncidentStatus;
import java.time.OffsetDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IncidentRepository extends JpaRepository<Incident, Long> {
    List<Incident> findAllByOrderByCreatedAtDesc();
    List<Incident> findByStatusInAndDueAtBefore(List<IncidentStatus> statuses, OffsetDateTime dateTime);
}
