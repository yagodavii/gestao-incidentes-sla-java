package br.com.incidentes.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import br.com.incidentes.domain.Incident;
import br.com.incidentes.domain.Priority;
import br.com.incidentes.repository.AppUserRepository;
import br.com.incidentes.repository.AuditEventRepository;
import br.com.incidentes.repository.IncidentRepository;
import br.com.incidentes.web.IncidentDtos.CreateIncidentRequest;
import br.com.incidentes.web.IncidentDtos.IncidentResponse;
import java.time.OffsetDateTime;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class IncidentServiceTest {

    @Mock private IncidentRepository incidentRepository;
    @Mock private AuditEventRepository auditEventRepository;
    @Mock private AppUserRepository userRepository;

    private IncidentService service;

    @BeforeEach
    void setUp() {
        service = new IncidentService(incidentRepository, auditEventRepository, userRepository);
    }

    @Test
    void deveCriarIncidenteComPrazoCalculado() {
        Incident incident = new Incident("Servidor lento", "Acesso degradado", Priority.HIGH,
                "solicitante@empresa.com", OffsetDateTime.now().plusHours(8));
        when(incidentRepository.save(any(Incident.class))).thenReturn(incident);

        IncidentResponse response = service.create(
                new CreateIncidentRequest("Servidor lento", "Acesso degradado", Priority.HIGH),
                "solicitante@empresa.com");

        assertEquals(Priority.HIGH, response.priority());
        assertEquals("solicitante@empresa.com", response.requesterEmail());
        verify(auditEventRepository).save(any());
    }

    @Test
    void deveConsultarIncidentePorId() {
        Incident incident = new Incident("Impressora", "Sem impressão", Priority.LOW,
                "solicitante@empresa.com", OffsetDateTime.now().plusHours(72));
        when(incidentRepository.findById(7L)).thenReturn(Optional.of(incident));

        IncidentResponse response = service.get(7L);

        assertEquals(Priority.LOW, response.priority());
    }
}
