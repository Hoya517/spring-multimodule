package com.hoya.multimodule.payment.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean("orderRestClient")
    public RestClient orderRestClient(@Value("${module.order.url}") String orderUrl) {
        return RestClient.builder().baseUrl(orderUrl).build();
    }
}
