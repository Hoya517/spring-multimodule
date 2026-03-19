package com.hoya.multimodule.order.client;

import com.hoya.multimodule.common.exception.BusinessException;
import com.hoya.multimodule.common.exception.ErrorCode;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.util.Map;

@Component
public class ProductClient {

    private final RestClient restClient;

    public ProductClient(@Qualifier("productRestClient") RestClient restClient) {
        this.restClient = restClient;
    }

    public long getPrice(Long productId) {
        try {
            Map<String, Object> response = restClient.get()
                    .uri("/products/{id}", productId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<Map<String, Object>>() {});

            if (response == null || response.get("data") == null) {
                throw new BusinessException(ErrorCode.NOT_FOUND);
            }

            @SuppressWarnings("unchecked")
            Map<String, Object> data = (Map<String, Object>) response.get("data");
            Number price = (Number) data.get("price");
            return price.longValue();
        } catch (RestClientResponseException e) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
    }
}
