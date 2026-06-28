package com.mstore.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@Service
public class SalesforceAuthService {

    @Value("${salesforce.client-id}")
    private String clientId;

    @Value("${salesforce.client-secret}")
    private String clientSecret;

    @Value("${salesforce.token-url}")
    private String tokenUrl;

    private Map<String, Object> tokenResponse;

    public String getAccessToken() {
        tokenResponse = fetchTokenResponse();
        return tokenResponse.get("access_token").toString();
    }

    public String getInstanceUrl() {
        if (tokenResponse == null) {
            tokenResponse = fetchTokenResponse();
        }

        System.out.println("Token Response: " + tokenResponse); // Debug log
        return tokenResponse.get("instance_url").toString();
    }

    private Map<String, Object> fetchTokenResponse() {
        RestTemplate restTemplate = new RestTemplate();

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("grant_type", "client_credentials");
        body.add("client_id", clientId);
        body.add("client_secret", clientSecret);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        HttpEntity<MultiValueMap<String, String>> request =
                new HttpEntity<>(body, headers);

        @SuppressWarnings("unchecked")
        ResponseEntity<Map<String, Object>> response =
                (ResponseEntity<Map<String, Object>>) (ResponseEntity<?>) restTemplate.postForEntity(tokenUrl, request, Map.class);

        return response.getBody();
    }
}



// package com.mstore.service;

// import org.springframework.beans.factory.annotation.Value;
// import org.springframework.http.HttpEntity;
// import org.springframework.http.HttpHeaders;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.stereotype.Service;
// import org.springframework.util.LinkedMultiValueMap;
// import org.springframework.util.MultiValueMap;
// import org.springframework.web.client.RestTemplate;
// import java.util.Map;

// @Service
// public class SalesforceAuthService {

//     @Value("${salesforce.client-id}")
//     private String clientId;

//     @Value("${salesforce.client-secret}")
//     private String clientSecret;

//     @Value("${salesforce.token-url}")
//     private String tokenUrl;

//     public String getAccessToken() {

//         RestTemplate restTemplate = new RestTemplate();

//         MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
//         body.add("grant_type", "client_credentials");
//         body.add("client_id", clientId);
//         body.add("client_secret", clientSecret);

//         HttpHeaders headers = new HttpHeaders();
//         headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

//         HttpEntity<MultiValueMap<String, String>> request =
//                 new HttpEntity<>(body, headers);

//         ResponseEntity<Map> response =
//                 restTemplate.postForEntity(tokenUrl, request, Map.class);

//         return response.getBody().get("access_token").toString();
//     }
// }