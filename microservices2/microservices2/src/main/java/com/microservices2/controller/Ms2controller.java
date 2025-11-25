package com.microservices2.controller;

import com.microservices2.client.MsgClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/v1/ms2")
public class Ms2controller {

    @Autowired
    private MsgClient msgClient ;

    @Autowired
    private RestTemplate restTemplate;

    //http://localhost:8082/api/v1/ms2/call
    @GetMapping("/call")
    public String getMsgFrmMs1(){

        return msgClient.getMessage();
    }

    //http://localhost:8082/api/v1/ms2/call2
    @GetMapping("/call2")
    public String fetchMagFrmMs1(){
      return   restTemplate.getForObject("http://microservices1/api/v1/message/ankush" ,String.class);
    }

}
