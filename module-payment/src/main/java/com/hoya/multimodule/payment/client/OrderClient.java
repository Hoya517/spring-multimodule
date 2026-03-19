package com.hoya.multimodule.payment.client;

import com.hoya.multimodule.common.exception.BusinessException;
import com.hoya.multimodule.common.exception.ErrorCode;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.util.Map;

@Component
public class OrderClient {

    private final RestClient restClient;

    public OrderClient(@Qualifier("orderRestClient") RestClient restClient) {
        this.restClient = restClient;
    }

    public long getTotalPrice(Long orderId) {
        try {
            Map<String, Object> response = restClient.get()
                    .uri("/orders/{id}", orderId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<Map<String, Object>>() {});

            if (response == null || response.get("data") == null) {
                throw new BusinessException(ErrorCode.NOT_FOUND);
            }

            @SuppressWarnings("unchecked")
            Map<String, Object> data = (Map<String, Object>) response.get("data");
            Number totalPrice = (Number) data.get("totalPrice");
            return totalPrice.longValue();
        } catch (RestClientResponseException e) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
    }
}
