package br.com.incidentes;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import br.com.incidentes.repository.AppUserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ApplicationContextTest {

    @Autowired
    private AppUserRepository appUserRepository;

    @Test
    void deveSubirAplicacaoComUsuariosIniciais() {
        assertNotNull(appUserRepository.findByEmailIgnoreCase("admin@incidentes.local").orElse(null));
    }
}
