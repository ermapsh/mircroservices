package com.ermapsh.ecommerce.api_gateway.filters;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
@Slf4j
public class AuthorizationGatewayFilterFactory
        extends AbstractGatewayFilterFactory<AuthorizationGatewayFilterFactory.Config> implements Ordered {

    public AuthorizationGatewayFilterFactory() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {

            String rolesHeader = exchange.getRequest()
                    .getHeaders()
                    .getFirst("X-User-Roles");
            log.debug("X-User-Roles: {}", rolesHeader);

            if (rolesHeader == null || rolesHeader.isBlank()) {
                log.warn("Authorization denied: User roles missing");

                exchange.getResponse()
                        .setStatusCode(HttpStatus.FORBIDDEN);

                return exchange.getResponse().setComplete();
            }

            List<String> userRoles = Arrays.stream(rolesHeader.split(","))
                    .map(String::trim)
                    .filter(role -> !role.isEmpty())
                    .toList();

            boolean isAuthorized = userRoles.stream()
                    .anyMatch(config.getRoles()::contains);

            if (!isAuthorized) {
                log.warn("Authorization denied. User roles: {}", userRoles);

                exchange.getResponse()
                        .setStatusCode(HttpStatus.FORBIDDEN);

                return exchange.getResponse().setComplete();
            }

            log.info("Authorization successful. User roles: {}", userRoles);

            return chain.filter(exchange);
        };
    }

    @Override
    public int getOrder() {
        return 1;
    }

    @Data
    public static class Config {
        private List<String> roles = List.of();
    }
}
