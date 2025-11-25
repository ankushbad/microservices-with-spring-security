package com.microservices2.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

    private static final String SECRET_KEY="my-super-secret-key" ;
    private static final long EXPIRATION_TIME= 86400000 ;

   public String validateToken(String jwtToken){
      return JWT.require(Algorithm.HMAC256(SECRET_KEY))
               .build()
               .verify(jwtToken)
               .getSubject();
   }
}
