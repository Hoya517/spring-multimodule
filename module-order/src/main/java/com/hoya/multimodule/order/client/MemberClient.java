package com.hoya.multimodule.order.client;

import com.hoya.multimodule.common.exception.BusinessException;
import com.hoya.multimodule.common.exception.ErrorCode;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

@Component
public class MemberClient {

    private final RestClient restClient;

    public MemberClient(@Qualifier("memberRestClient") RestClient restClient) {
        this.restClient = restClient;
    }

    public void validateExists(Long memberId) {
        try {
            restClient.get()
                    .uri("/members/{id}", memberId)
                    .retrieve()
                    .toBodilessEntity();
        } catch (RestClientResponseException e) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
    }
}
