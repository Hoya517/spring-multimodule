package com.hoya.multimodule.order.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean("memberRestClient")
    public RestClient memberRestClient(@Value("${module.member.url}") String memberUrl) {
        return RestClient.builder().baseUrl(memberUrl).build();
    }

    @Bean("productRestClient")
    public RestClient productRestClient(@Value("${module.product.url}") String productUrl) {
        return RestClient.builder().baseUrl(productUrl).build();
    }
}
