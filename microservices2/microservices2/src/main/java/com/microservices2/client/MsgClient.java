package com.microservices2.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="microservices1")
public interface MsgClient {

    @GetMapping("/api/v1/message/getMessage")
    public String getMessage();
}
