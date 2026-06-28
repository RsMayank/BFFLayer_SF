package com.mstore.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Map;

@Service
public class SalesforceProductService {

    @Value("${salesforce.apex-url}")
    private String apexUrl; // e.g. /services/apexrest/products

    private final SalesforceAuthService authService;

    public SalesforceProductService(SalesforceAuthService authService) {
        this.authService = authService;
    }

    public List<Map<String, Object>> getAllProducts() {
        String accessToken = authService.getAccessToken();
        String instanceUrl = authService.getInstanceUrl();

        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(accessToken);

        HttpEntity<Void> request = new HttpEntity<>(headers);

        @SuppressWarnings("unchecked")
        ResponseEntity<List<Map<String, Object>>> response = (ResponseEntity<List<Map<String, Object>>>) (ResponseEntity<?>) restTemplate.exchange(
                instanceUrl + apexUrl,
                HttpMethod.GET,
                request,
                List.class
        );

        return response.getBody();
    }
}