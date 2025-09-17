package com.Microservices1.Jwt;


//import java.util.Date;

import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

@Service
public class JwtServices {
 private static final String SECRET_KEY = "secretkey12345" ;
 private static final long EXPIRY_TIME = 86400000; // 1 day
 
// public String genrateToken(String username , String role ) {
//	 return JWT.create()
//			 .withSubject(username)
//			 .withClaim("role" , role)
//			 .withIssuedAt(new Date())
//			 .withExpiresAt(new Date(System.currentTimeMillis()+EXPIRY_TIME))
//			 .sign(Algorithm.HMAC256(SECRET_KEY));
// }
 
 // Validate token and return user name  call in JWTFilter class
 public String validateTokenAndRetrieveSubject(String Token) {
	 return JWT.require(Algorithm.HMAC256(SECRET_KEY))
			 .build()
			 .verify(Token)
			 .getSubject();
 }
}

