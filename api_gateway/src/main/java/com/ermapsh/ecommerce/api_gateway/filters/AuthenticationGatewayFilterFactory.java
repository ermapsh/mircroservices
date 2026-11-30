package com.ermapsh.ecommerce.api_gateway.filters;

import com.ermapsh.ecommerce.api_gateway.service.JwtService;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
public class AuthenticationGatewayFilterFactory extends AbstractGatewayFilterFactory<AuthenticationGatewayFilterFactory.Config> implements Ordered {

    private final JwtService jwtService;

    public AuthenticationGatewayFilterFactory(JwtService jwtService) {
        super(Config.class);
        this.jwtService = jwtService;
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {

            if (!config.isEnabled()) return chain.filter(exchange);

            String AuthorizationHeader = exchange.getRequest().getHeaders().getFirst("Authorization");
            if (AuthorizationHeader == null) {
                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                return exchange.getResponse().setComplete();
            }

            String token = AuthorizationHeader.substring(7).trim();

//            check valid or not
            Long userId = jwtService.getUserIdFromToken(token);
            List<String> roles = jwtService.getUserRoleFromToken(token);
            log.info("Authentication: User ID = {}", userId);
            log.info("Authentication: User Roles = {}", roles);
            var modifiedRequest = exchange.getRequest()
                    .mutate()
                    .headers(headers -> {
                        headers.remove("X-User-Id");
                        headers.remove("X-User-Roles");

                        headers.set("X-User-Id", userId.toString());
                        headers.set("X-User-Roles", String.join(",", roles));
                    })
                    .build();


            var modifiedExchange = exchange.mutate()
                    .request(modifiedRequest)
                    .build();
            return chain.filter(modifiedExchange);
        };
    }

    @Data
    public static class Config {
        private boolean isEnabled = true;
    }

    @Override
    public int getOrder() {
        return 0;
    }

}
