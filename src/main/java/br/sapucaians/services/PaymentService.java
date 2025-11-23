package br.sapucaians.services;

import br.sapucaians.dto.PixCobrancaRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;


import java.util.HashMap;
import java.util.Map;

@Service
public class PaymentService {

    @Autowired
    private WebClient webClient;

    @Autowired
    private EfiTokenService efiTokenService;

    public String gerarCobrancaPix(PixCobrancaRequest req) {
        String url = "/v2/cob";

        Map<String, Object> body = new HashMap<>();
        body.put("calendario", Map.of("expiracao", 3600));
        body.put("devedor", Map.of("nome", "Alisson", "cpf", "14532854407"));
        body.put("valor", Map.of("original", "1.00"));
        body.put("chave", "2fd526fd-a632-4a02-a50c-12f23d429889");
        body.put("solicitacaoPagador", "Testando");

        return webClient.post().uri(url).headers(httpHeaders -> httpHeaders.setBearerAuth(efiTokenService.token)).bodyValue(body)
                .retrieve().bodyToMono(String.class).block();
    }
}
