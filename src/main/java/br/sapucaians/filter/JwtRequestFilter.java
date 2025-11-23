package br.sapucaians.filter;

import br.sapucaians.detail.AccountDetailService;
import br.sapucaians.jwt.JwtService;
import com.auth0.jwt.exceptions.TokenExpiredException;
import com.auth0.jwt.interfaces.Claim;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class JwtRequestFilter extends OncePerRequestFilter {


    private AccountDetailService detailService;


    private JwtService jwtService;

    public JwtRequestFilter(AccountDetailService detailService, JwtService jwtService) {
        this.detailService = detailService;
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {

        String authorizationHeader = request.getHeader("Authorization");

        String token = null;
        String username = null;

        // Verifica se o header Authorization contém o token JWT
        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            token = authorizationHeader.substring(7);  // Remove o prefixo "Bearer "
            try {
                // Extrai o username e outros dados do token JWT
                username = jwtService.extractUsername(token);  // Função para extrair o username do JWT
                Map<String , Claim> claims = jwtService.decodeToken(token).getClaims();  // Extrai todas as claims do JWT

                // Neste exemplo, extraímos as permissões do token diretamente
                List<String> roles = claims.get("authorities").asList(String.class);  // Supondo que o JWT contenha uma claim "roles"

                if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    // Cria uma lista de authorities (roles) para o usuário
                    List<GrantedAuthority> authorities = new ArrayList<>();
                    roles.forEach(role -> authorities.add(new SimpleGrantedAuthority(role)));

                    // Cria o objeto de autenticação com base nas informações do token JWT
                    UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                            username, null, authorities);  // Não precisamos da senha aqui

                    // Adiciona detalhes da requisição
                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                    // Define o contexto de segurança com o usuário autenticado
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            } catch (TokenExpiredException e){
                logger.error(e.getMessage());
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json");
                response.getWriter().write("{\"erro\": \"Token expirado. Por favor, faça login novamente.\"}");
                response.getWriter().flush(); // Garante que a resposta seja enviada
                return;
            } catch (Exception e) {
                response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
            }
        }

        chain.doFilter(request, response);
    }
}
