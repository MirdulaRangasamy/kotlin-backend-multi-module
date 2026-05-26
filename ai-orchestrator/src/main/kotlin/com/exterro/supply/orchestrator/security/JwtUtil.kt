



   package com.exterro.supply.orchestrator.security

   import io.jsonwebtoken.Claims
   import io.jsonwebtoken.Jwts
   import io.jsonwebtoken.SignatureAlgorithm
   import io.jsonwebtoken.security.Keys
   import org.springframework.stereotype.Component
   import java.util.*
   import javax.crypto.SecretKey

   @Component
   class JwtUtil {
       private val secretString = "45xJKVrJuJrPpKNMaeYfQuy4EXpDgE0TYG2YWufAnM6"
       private val secretKey: SecretKey = Keys.hmacShaKeyFor(secretString.toByteArray())

       fun generateToken(username: String, role: String): String {
           return Jwts.builder()
               .setSubject(username)
               .claim("role", role)
               .setIssuedAt(Date())
               .setExpiration(Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10))
               .signWith(secretKey, SignatureAlgorithm.HS256)
               .compact()
       }

       fun extractAllClaims(token: String): Claims {
           return Jwts.parserBuilder()
               .setSigningKey(secretKey)
               .build()
               .parseClaimsJws(token)
               .body
       }

       fun isTokenValid(token: String): Boolean = try {
           extractAllClaims(token)
           true
       } catch (e: Exception) {
           false
       }
   }