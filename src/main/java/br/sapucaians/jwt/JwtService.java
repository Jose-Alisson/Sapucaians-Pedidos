package br.sapucaians.jwt;

import br.sapucaians.detail.AccountDetail;
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JwtService {

    @Value("${api.security.key}")
    private String key;

    public String extractUsername(String token) {
        DecodedJWT jwt = decodeToken(token);
        return jwt.getSubject();
    }

    // Extrai a data de expiração do token JWT
    public Date extractExpiration(String token) {
        DecodedJWT jwt = decodeToken(token);
        return jwt.getExpiresAt();
    }

    // Decodifica e valida o token JWT
    public DecodedJWT decodeToken(String token) {
        Algorithm algorithm = Algorithm.HMAC256(key);  // Algoritmo que o Auth0 utiliza para assinar o token
        JWTVerifier verifier = JWT.require(algorithm)
                .build();
        return verifier.verify(token);
    }

    // Verifica se o token está expirado
    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    public String generateToken(AccountDetail userDetails, boolean willExpire) {
        var roles = SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();

        if(!willExpire && roles.contains("admin")){
            return createTokenNotExpiry(userDetails);
        }

        return createToken(userDetails);
    }

    private String createTokenNotExpiry(AccountDetail userDetails) {
        Algorithm algorithm = Algorithm.HMAC256(key);

        return JWT.create()
                .withSubject(userDetails.getUsername())
                .withIssuedAt(new Date(System.currentTimeMillis()))
                .withClaim("authorities", userDetails.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList())
                .sign(algorithm);
    }

    // Gera um token JWT usando os detalhes do usuário
    public String generateToken(AccountDetail userDetails) {
        return createToken(userDetails);
    }

    // Cria o token JWT com informações e expiração
    private String createToken(AccountDetail userDetails) {
        Algorithm algorithm = Algorithm.HMAC256(key);

        return JWT.create()
                .withSubject(userDetails.getUsername())
                .withIssuedAt(new Date(System.currentTimeMillis()))
                .withClaim("authorities", userDetails.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList())
                .withExpiresAt(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10))  // 10 horas de validade
                .sign(algorithm);
    }

    // Valida o token JWT comparando o username e verificando se o token está expirado
    public Boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }
}
