package br.com.incidentes.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.OffsetDateTime;
import org.junit.jupiter.api.Test;

class IncidentTest {

    @Test
    void deveIniciarComoAberto() {
        Incident incident = new Incident("VPN indisponível", "Equipe sem acesso", Priority.HIGH,
                "pessoa@empresa.com", OffsetDateTime.now().plusHours(8));

        assertEquals(IncidentStatus.OPEN, incident.getStatus());
        assertEquals(Priority.HIGH, incident.getPriority());
    }

    @Test
    void deveIniciarAtendimentoAoDesignarAnalista() {
        Incident incident = incident();

        incident.assignTo("analista@empresa.com");

        assertEquals(IncidentStatus.IN_PROGRESS, incident.getStatus());
        assertEquals("analista@empresa.com", incident.getAssigneeEmail());
    }

    @Test
    void naoPodeResolverSemIniciar() {
        Incident incident = incident();

        assertThrows(IllegalStateException.class, () -> incident.changeStatus(IncidentStatus.RESOLVED));
        assertThrows(IllegalStateException.class, () -> incident.changeStatus(IncidentStatus.CLOSED));
    }

    @Test
    void deveEscalarPrioridade() {
        Incident incident = incident();

        incident.escalate();

        assertEquals(Priority.HIGH, incident.getPriority());
    }

    private Incident incident() {
        return new Incident("E-mail indisponível", "Falha no serviço", Priority.MEDIUM,
                "pessoa@empresa.com", OffsetDateTime.now().plusHours(24));
    }
}
