package co.shravan.notification_management_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {
    @Value("${tata.telecom.baseurl}")
    private String tatatelecombaseUrl;

    @Bean(name = "tataTelecom")
    public WebClient tataTelecomWebClient(WebClient.Builder webclient){
        return WebClient.builder().baseUrl(tatatelecombaseUrl).build();
    }
}
