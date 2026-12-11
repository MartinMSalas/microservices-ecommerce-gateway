package ar.microservices.ecommerce.gateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/*
 * Author: m
 * Date: 11/12/26
 * Project Name: gateway
 * Description: beExcellent
 */
@Configuration
public class GatewayConfig {
    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder){
        return builder.routes()
                .route("product-service", r -> r
                        .path("/api/products/**")
                        .uri("lb://PRODUCT-SERVICE"))
                .route("eureka-server", r -> r
                        .path("/eureka/main")
                        .uri("http://localhost:8761")
                        .createGatewayFilterSpec("") )
                .route("eureka-server-static", r -> r
                        .path("/eureka/**")
                        .uri("http://localhost:8761"))
                .route("user-service", r -> r
                        .path("/api/v1/users/**")
                        .uri("lb://USER-SERVICE"))
                .route("order-service", r -> r
                        .path("/api/v1/orders/**","/api/v1/carts/**")
                        .uri("lb://ORDER-SERVICE"))
                .build();
    }
}
            - id: eureka-server
uri: http://localhost:8761
predicates:
        - Path=/eureka/main
filters:
        - SetPath=/


- id: eureka-server-static
uri: http://localhost:8761
predicates:
        - Path=/eureka/**


 - id: user-service
 uri: lb://USER-SERVICE
 predicates:
 - Path=/api/v1/users/**
 - id: order-service
 uri: lb://ORDER-SERVICE
 predicates:
 - Path=/api/v1/orders/**,/api/v1/carts/** # Nota: las rutas múltiples van separadas por coma, no por espacio