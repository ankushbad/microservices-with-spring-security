package com.microservices1.config;

import com.microservices1.dto.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name="demo.springSecurity1")
public interface MsgClient {

    @GetMapping("api/v1/auth/getUser")
    public User getUserDetails(@RequestParam String username, @RequestHeader("Authorization") String token);

}
