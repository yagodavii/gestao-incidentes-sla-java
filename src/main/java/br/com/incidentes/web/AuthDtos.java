package br.com.incidentes.web;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public final class AuthDtos {
    private AuthDtos() { }

    public record LoginRequest(@Email @NotBlank String email, @NotBlank String password) { }

    public record TokenResponse(String token, String type, long expiresInSeconds) { }
}
