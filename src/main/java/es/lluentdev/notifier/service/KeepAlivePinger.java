package es.lluentdev.notifier.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/**
 * Se hace ping a sí mismo a través de la URL pública cada 10 minutos para que
 * Render no duerma el servicio (lo duerme tras 15 minutos sin peticiones).
 * Solo actúa en Render, donde existe la variable RENDER_EXTERNAL_URL.
 */
@Component
public class KeepAlivePinger {

    private final RestClient restClient = RestClient.create();
    private final String externalUrl;

    public KeepAlivePinger(@Value("${RENDER_EXTERNAL_URL:}") String externalUrl) {
        this.externalUrl = externalUrl;
    }

    @Scheduled(fixedRate = 600000, initialDelay = 600000)
    public void ping() {
        if (externalUrl.isBlank()) {
            return; // En local no hace falta
        }
        try {
            restClient.get()
                    .uri(externalUrl + "/api/v1/giveaways/ping")
                    .retrieve()
                    .toBodilessEntity();
        } catch (Exception e) {
            System.err.println("⚠️ Error en el ping keep-alive: " + e.getMessage());
        }
    }
}
