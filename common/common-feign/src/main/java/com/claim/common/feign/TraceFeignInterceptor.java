package com.claim.common.feign;

import com.claim.common.core.trace.TraceIds;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.stereotype.Component;

@Component
public class TraceFeignInterceptor implements RequestInterceptor {

    @Override
    public void apply(RequestTemplate template) {
        template.header(TraceIds.HEADER, TraceIds.currentOrCreate());
    }
}
