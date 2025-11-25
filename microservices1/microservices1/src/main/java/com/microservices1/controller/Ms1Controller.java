package com.microservices1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/message")
public class Ms1Controller {

    @GetMapping("/getMessage")
    public String getMessage(){
        return "hello ankush" ;

    }

    @GetMapping("/ankush")
    public String helloAnkush(){

        return "hello ankush badole bhau" ;
    }

}
