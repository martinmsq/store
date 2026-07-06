package com.martinmsq.store.config;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * This bean separates OpenApi endpoint documentation based on the path.
 */

@Configuration
public class OpenApiConfig {
    @Bean
    public GroupedOpenApi adminApi() {
        return GroupedOpenApi.builder()
                .group("Admin")
                .pathsToMatch("/api/admin/**")
                .build();
    }

    @Bean
    public GroupedOpenApi userApi() {
        return GroupedOpenApi.builder()
                .group("User")
                .pathsToMatch("/api/users/**")
                .build();
    }

    @Bean
    public GroupedOpenApi productApi() {
        return GroupedOpenApi.builder()
                .group("Product")
                .pathsToMatch("/api/products/**")
                .build();
    }

    @Bean
    public GroupedOpenApi orderApi() {
        return GroupedOpenApi.builder()
                .group("Order")
                .pathsToMatch("/api/orders/**")
                .build();
    }

    @Bean
    public GroupedOpenApi orderItems() {
        return GroupedOpenApi.builder()
                .group("OrderItems")
                .pathsToMatch("/api/orderitems/**")
                .build();
    }

    @Bean
    public GroupedOpenApi cartApi() {
        return GroupedOpenApi.builder()
                .group("Cart")
                .pathsToMatch("/api/carts/**")
                .build();
    }

    @Bean
    public GroupedOpenApi cartItemsApi() {
        return GroupedOpenApi.builder()
                .group("CartItems")
                .pathsToMatch("/api/cartitems/**")
                .build();
    }
}
