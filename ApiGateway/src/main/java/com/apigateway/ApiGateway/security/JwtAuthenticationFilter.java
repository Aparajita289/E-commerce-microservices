package com.apigateway.ApiGateway.security;

import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import org.apache.http.HttpHeaders;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter implements GlobalFilter {

    private final JwtAuthenticationUtil jwtAuthenticationUtil;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        try{
            ServerHttpRequest request=exchange.getRequest();
            if(isPublicEndpoint(request)){
                return chain.filter(exchange);
            }
            final String requestTokenHeader = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
            if(requestTokenHeader==null || !requestTokenHeader.startsWith("Bearer")){
                return this.onError(exchange, "Missing Authorization header", HttpStatus.UNAUTHORIZED);
            }
            String token = requestTokenHeader.substring(7);
            Claims claims = jwtAuthenticationUtil.validateToken(token);
            String username = claims.getSubject();
            String userId = claims.get("userId").toString();
            String role = claims.get("role").toString();

            ServerHttpRequest modifiedRequest = request.mutate()
                    .header("X-User-Name", username)
                    .header("X-User-Id", userId)
                    .header("X-User-Role", role)
                    .build();
            return chain.filter(exchange.mutate().request(modifiedRequest).build());
        } catch (Exception e) {
            return this.onError(exchange, "Invalid JWT token", HttpStatus.UNAUTHORIZED);
        }
    }
    private Mono<Void> onError(ServerWebExchange exchange, String err, HttpStatus httpStatus) {
        exchange.getResponse().setStatusCode(httpStatus);
        DataBuffer buffer = exchange.getResponse()
                .bufferFactory()
                .wrap(err.getBytes(StandardCharsets.UTF_8));
        return exchange.getResponse().writeWith(Mono.just(buffer));
    }
    private Boolean isPublicEndpoint(ServerHttpRequest request){
        String path = request.getURI().getPath();
        return path.contains("/login") || path.contains("/auth/login") || path.contains("/auth/signup");
    }
}
