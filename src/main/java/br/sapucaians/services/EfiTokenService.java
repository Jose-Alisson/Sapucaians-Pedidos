package br.sapucaians.services;

import br.sapucaians.config.EfiRestTemplateConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.HashMap;
import java.util.Map;

@Service
public class EfiTokenService {

    public String token;

    @Autowired
    private WebClient webClient;

    @Value("${efi.client.id}")
    private String clientId;

    @Value("${efi.client.secret}")
    private String clientSecret;

    @Scheduled(fixedRate = 1000 * 60 * 55)
    public void authenticate(){

        Map<String, String> map = new HashMap<>();
        map.put("grant_type", "client_credentials");

        webClient.post().uri("/oauth/token").headers( httpHeaders -> {
            httpHeaders.setContentType(MediaType.APPLICATION_JSON);
            httpHeaders.setBasicAuth(clientId, clientSecret);
        }).bodyValue(map).retrieve().bodyToMono(Map.class).subscribe(data -> {
            this.token = (String) data.get("access_token");
        });
    }
}
