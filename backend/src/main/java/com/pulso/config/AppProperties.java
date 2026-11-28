package com.pulso.config;

import java.time.ZoneId;
import java.util.List;
import org.springframework.boot.context.properties.ConfigurationProperties;

/** Propiedades tipadas de la aplicación (se leen de application.properties / variables de entorno). */
public final class AppProperties {

    private AppProperties() {
    }

    @ConfigurationProperties("pulso.jwt")
    public record Jwt(String secret, long accessTokenMinutes, long refreshTokenDays) {
    }

    @ConfigurationProperties("pulso.security")
    public record Security(boolean cookieSecure, List<String> allowedOrigins) {
    }

    @ConfigurationProperties("pulso.business")
    public record Negocio(ZoneId timezone) {
    }

    @ConfigurationProperties("pulso.demo-data")
    public record DemoData(boolean enabled) {
    }
}
