package com.claim.bootstrap;

import com.claim.common.core.error.ErrorCode;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("local")
class ClaimBootstrapApplicationTest {

    @LocalServerPort
    int port;

    @Autowired
    TestRestTemplate restTemplate;

    @Test
    void startsOnLocalProfile() {
        ResponseEntity<Map> health = restTemplate.getForEntity("http://127.0.0.1:" + port + "/actuator/health", Map.class);
        assertEquals(HttpStatus.OK, health.getStatusCode());
        assertEquals("UP", health.getBody().get("status"));
    }

    @Test
    void llmCallFailsWhenOllamaDown() {
        ResponseEntity<Map> response = restTemplate.postForEntity(
                "http://127.0.0.1:" + port + "/internal/llm/complete",
                "ping",
                Map.class);
        assertEquals(HttpStatus.SERVICE_UNAVAILABLE, response.getStatusCode());
        assertEquals(ErrorCode.LLM_UNAVAILABLE.name(), response.getBody().get("code"));
    }
}
