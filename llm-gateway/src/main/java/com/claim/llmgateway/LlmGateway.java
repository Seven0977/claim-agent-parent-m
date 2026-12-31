package com.claim.llmgateway;

import com.claim.common.core.error.ErrorCode;
import com.claim.common.core.exception.BizException;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
public class LlmGateway {

    private final LlmProperties properties;

    public LlmGateway(LlmProperties properties) {
        this.properties = properties;
    }

    public String complete(String prompt) {
        if (properties.getDeepseek().isEnabled() || !"ollama".equalsIgnoreCase(properties.getProvider())) {
            throw new BizException(ErrorCode.LLM_UNAVAILABLE, "LLM_UNAVAILABLE");
        }
        try {
            ChatModel model = OllamaChatModel.builder()
                    .baseUrl(properties.getOllama().getBaseUrl())
                    .modelName(properties.getOllama().getModel())
                    .timeout(Duration.ofSeconds(3))
                    .maxRetries(0)
                    .build();
            return model.chat(prompt == null ? "" : prompt);
        } catch (BizException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new BizException(ErrorCode.LLM_UNAVAILABLE, "LLM_UNAVAILABLE");
        }
    }
}
