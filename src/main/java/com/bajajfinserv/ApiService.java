package com.bajajfinserv;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ApiService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private static final String GENERATE_WEBHOOK_URL = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
    private static final String TEST_WEBHOOK_BASE_URL = "https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA";

    public void executeAssignment() {
        try {
            // Step 1: Generate Webhook and get accessToken
            System.out.println("\n[STEP 1] Generating Webhook...");
            WebhookResponse webhookResponse = generateWebhook();
            System.out.println("✓ Webhook URL: " + webhookResponse.getWebhookUrl());
            System.out.println("✓ Access Token: " + webhookResponse.getAccessToken());

            // Step 2: Execute SQL Query
            System.out.println("\n[STEP 2] Executing SQL Query...");
            String sqlQuery = getSqlQuery();
            System.out.println("✓ SQL Query Generated:");
            System.out.println(sqlQuery);

            // Step 3: Test SQL Query locally
            System.out.println("\n[STEP 3] Testing SQL Query Locally...");
            List<Map<String, Object>> results = jdbcTemplate.queryForList(sqlQuery);
            System.out.println("✓ Query Results:");
            for (Map<String, Object> row : results) {
                System.out.println("  " + row);
            }

            // Step 4: Submit to Webhook
            System.out.println("\n[STEP 4] Submitting to Test Webhook...");
            submitToWebhook(webhookResponse.getWebhookUrl(), webhookResponse.getAccessToken(), sqlQuery);
            System.out.println("✓ Submission Successful!");

        } catch (Exception e) {
            System.err.println("✗ Error during execution: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private WebhookResponse generateWebhook() throws Exception {
        // Registration payload
        Map<String, String> payload = new HashMap<>();
        payload.put("name", "Yash");
        payload.put("regNo", "22BCE10239");
        payload.put("email", "yash022@vitbhopal.ac.in");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, String>> request = new HttpEntity<>(payload, headers);

        System.out.println("Sending request to: " + GENERATE_WEBHOOK_URL);
        System.out.println("Payload: " + payload);

        ResponseEntity<String> response = restTemplate.postForEntity(
            GENERATE_WEBHOOK_URL,
            request,
            String.class
        );

        System.out.println("Response Status: " + response.getStatusCode());
        System.out.println("Response Body: " + response.getBody());

        if (response.getStatusCode() != HttpStatus.OK && response.getStatusCode() != HttpStatus.CREATED) {
            throw new RuntimeException("Failed to generate webhook: " + response.getStatusCode());
        }

        ObjectMapper mapper = new ObjectMapper();
        JsonNode jsonNode = mapper.readTree(response.getBody());

        // Handle different possible response formats
        WebhookResponse webhookResponse = new WebhookResponse();
        
        // Try different field names that might be in the response
        JsonNode webhookUrlNode = jsonNode.has("webhook_url") ? jsonNode.get("webhook_url") :
                                 jsonNode.has("webhookUrl") ? jsonNode.get("webhookUrl") :
                                 jsonNode.has("url") ? jsonNode.get("url") : null;
        
        JsonNode accessTokenNode = jsonNode.has("accessToken") ? jsonNode.get("accessToken") :
                                  jsonNode.has("access_token") ? jsonNode.get("access_token") :
                                  jsonNode.has("token") ? jsonNode.get("token") : null;

        if (webhookUrlNode == null || accessTokenNode == null) {
            throw new RuntimeException("Invalid response format. Response: " + response.getBody());
        }

        webhookResponse.setWebhookUrl(webhookUrlNode.asText());
        webhookResponse.setAccessToken(accessTokenNode.asText());

        return webhookResponse;
    }

    private String getSqlQuery() {
        // H2-compatible SQL query for Question 2
        // For every department, calculate average age of employees with salary > 70000
        // and produce concatenated string of at most 10 employee names
        return """
            SELECT 
                d.DEPARTMENT_NAME,
                CAST(AVG(TIMESTAMPDIFF(YEAR, e.DOB, CURRENT_DATE)) AS DECIMAL(10,2)) AS AVERAGE_AGE,
                GROUP_CONCAT(
                    CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) 
                    ORDER BY e.EMP_ID 
                    SEPARATOR ', '
                ) AS EMPLOYEE_LIST
            FROM DEPARTMENT d
            INNER JOIN EMPLOYEE e ON d.DEPARTMENT_ID = e.DEPARTMENT
            WHERE e.EMP_ID IN (
                SELECT DISTINCT EMP_ID 
                FROM PAYMENTS 
                WHERE AMOUNT > 70000
            )
            GROUP BY d.DEPARTMENT_ID, d.DEPARTMENT_NAME
            ORDER BY d.DEPARTMENT_ID DESC
            """.trim();
    }

    private void submitToWebhook(String webhookUrl, String accessToken, String sqlQuery) throws Exception {
        Map<String, String> payload = new HashMap<>();
        payload.put("finalQuery", sqlQuery);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + accessToken);

        HttpEntity<Map<String, String>> request = new HttpEntity<>(payload, headers);

        ResponseEntity<String> response = restTemplate.postForEntity(
            webhookUrl,
            request,
            String.class
        );

        if (response.getStatusCode() != HttpStatus.OK && response.getStatusCode() != HttpStatus.CREATED) {
            throw new RuntimeException("Failed to submit to webhook: " + response.getStatusCode());
        }

        System.out.println("Response from webhook: " + response.getBody());
    }

    // Inner class for webhook response
    private static class WebhookResponse {
        private String webhookUrl;
        private String accessToken;

        public String getWebhookUrl() {
            return webhookUrl;
        }

        public void setWebhookUrl(String webhookUrl) {
            this.webhookUrl = webhookUrl;
        }

        public String getAccessToken() {
            return accessToken;
        }

        public void setAccessToken(String accessToken) {
            this.accessToken = accessToken;
        }
    }
}
