package br.sapucaians.config;

import io.netty.handler.ssl.SslContext;
import io.netty.handler.ssl.SslContextBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;

import javax.net.ssl.KeyManagerFactory;
import java.io.InputStream;
import java.security.KeyStore;

@Configuration
public class EfiRestTemplateConfig {

    @Value("${efi.api.url}")
    private String api;

    @Bean
    public WebClient webClient() throws Exception {

        KeyStore keyStore = KeyStore.getInstance("PKCS12");
        try (InputStream keyStoreStream = new ClassPathResource("cert.p12").getInputStream()) {
            keyStore.load(keyStoreStream, "".toCharArray());
        }

        KeyManagerFactory kmf = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
        kmf.init(keyStore, "".toCharArray());

        SslContext sslContext = SslContextBuilder.forClient()
                .keyManager(kmf)
                .build(); // Esse é do tipo correto!


        HttpClient httpClient = HttpClient.create()
                .secure(spec -> spec.sslContext(sslContext));


        return WebClient.builder()
                .clientConnector(new ReactorClientHttpConnector(httpClient))
                .baseUrl(api)
                .build();
    }

}