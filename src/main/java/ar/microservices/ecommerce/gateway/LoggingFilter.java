package ar.microservices.ecommerce.gateway;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/*
 * Author: m
 * Date: 3/12/26
 * Project Name: gateway
 * Description: beExcellent
 */
@Slf4j
@Component
public class LoggingFilter implements GlobalFilter, Ordered {

//    @Override
//    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
//        log.info("Incoming request to: {}", exchange.getRequest().getPath());
//        return chain.filter(exchange);
//    }
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        log.info("Incoming request to: {}", exchange.getRequest().getPath());
        return chain.filter(exchange)
                .doFinally(signal -> {
                    // Opcional: registrar después de completar el request
                    log.info("Request completed for: {}", exchange.getRequest().getPath());
                });
    }
    @Override
    public int getOrder() {
        return -1; // Asegurar una ejecución temprana, para poder obtener información de la ruta
    }

}
