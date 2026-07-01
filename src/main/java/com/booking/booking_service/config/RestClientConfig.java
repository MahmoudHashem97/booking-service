package com.booking.booking_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig
{

    @Bean
    RestClient eventServiceRestClient(
            RestClient.Builder builder,
            @Value("${event-service.base-url}") String eventServiceBaseUrl
    )
    {
        return builder
                .baseUrl(eventServiceBaseUrl)
                .build();
    }
}
