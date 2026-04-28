package com.flamingo.gateway.config;

import org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions;
import org.springframework.cloud.gateway.server.mvc.filter.LoadBalancerFilterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

@Configuration
public class RouteConfig {

    @Bean
    public RouterFunction<ServerResponse> sessionRoutes() {
        return GatewayRouterFunctions.route("session-routes")
                .GET("/sessions/v1/**", HandlerFunctions.http())
                .POST("/sessions/v1/**", HandlerFunctions.http())
                .filter(LoadBalancerFilterFunctions.lb("ttt-session"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> sessionHealthRoutes() {
        return GatewayRouterFunctions.route("engine-routes")
                .GET("/sessions/actuator/**", HandlerFunctions.http())
                .before(BeforeFilterFunctions.stripPrefix(1))
                .filter(LoadBalancerFilterFunctions.lb("ttt-session"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> engineRoutes() {
        return GatewayRouterFunctions.route("engine-routes")
                .GET("/engine/v1/**", HandlerFunctions.http())
                .POST("/engine/v1/**", HandlerFunctions.http())
                .filter(LoadBalancerFilterFunctions.lb("ttt-engine"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> engineHealthRoutes() {
        return GatewayRouterFunctions.route("engine-routes")
                .GET("/engine/actuator/**", HandlerFunctions.http())
                .before(BeforeFilterFunctions.stripPrefix(1))
                .filter(LoadBalancerFilterFunctions.lb("ttt-engine"))
                .build();
    }

}
