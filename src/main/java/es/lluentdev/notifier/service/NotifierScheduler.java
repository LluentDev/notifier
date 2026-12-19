package es.lluentdev.notifier.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Clase que programa las tareas de notificación automática.
 */

@Component
public class NotifierScheduler {

    private final NotifierService giveAwayService;

    public NotifierScheduler(NotifierService giveAwayService) {

        this.giveAwayService = giveAwayService;
    }

    /**
     * Método que se ejecuta automáticamente para comprobar nuevas ofertas.
     */
    // initialDelay: la primera comprobación espera una hora para no adelantarse
    // a la carga silenciosa del arranque (si no, enviaría todas las ofertas actuales).
    @Scheduled(fixedRate = 3600000, initialDelay = 3600000)
    public void checkForNewDealsAutomatically() {
        System.out.println("🤖 Ejecutando comprobación automática de ofertas...");
        giveAwayService.checkAndNotifyNewGames();
    }
}
