package br.com.incidentes.config;

import br.com.incidentes.domain.AppUser;
import br.com.incidentes.domain.UserRole;
import br.com.incidentes.repository.AppUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedUsers(AppUserRepository repository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (!repository.existsByEmailIgnoreCase("admin@incidentes.local")) {
                repository.save(new AppUser("Administrador", "admin@incidentes.local",
                        passwordEncoder.encode("admin123"), UserRole.ADMIN));
            }
            if (!repository.existsByEmailIgnoreCase("analista@incidentes.local")) {
                repository.save(new AppUser("Analista de Suporte", "analista@incidentes.local",
                        passwordEncoder.encode("analista123"), UserRole.ANALYST));
            }
            if (!repository.existsByEmailIgnoreCase("solicitante@incidentes.local")) {
                repository.save(new AppUser("Solicitante", "solicitante@incidentes.local",
                        passwordEncoder.encode("solicitante123"), UserRole.REQUESTER));
            }
        };
    }
}
