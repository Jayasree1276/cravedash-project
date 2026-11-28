
package soa;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.uri;
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;

@Configuration
public class GatewayRouteConfig {

    @Bean
    public RouterFunction<ServerResponse> authRoute() {

        return route("auth-service")
                .POST("/auth/login", http())
                .POST("/auth/register", http())
                .before(uri("http://localhost:8004"))
                .build();
    }
}
