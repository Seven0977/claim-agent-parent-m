package com.claim.bootstrap;

import com.claim.common.core.api.ApiResponse;
import com.claim.llmgateway.LlmGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/internal/llm")
public class LlmProbeController {

    private final LlmGateway llmGateway;

    public LlmProbeController(LlmGateway llmGateway) {
        this.llmGateway = llmGateway;
    }

    @PostMapping("/complete")
    public ApiResponse<String> complete(@RequestBody(required = false) String prompt) {
        return ApiResponse.ok(llmGateway.complete(prompt));
    }
}
