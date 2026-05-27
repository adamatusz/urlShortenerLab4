package org.example.urlcleaner.service;

import lombok.extern.slf4j.Slf4j;
import org.example.urlcleaner.model.Link;
import org.example.urlcleaner.repository.LinkRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

@Slf4j // Dostęp do obiektu "log"
@Service
public class UrlCleanerService {

    private final LinkRepository linkRepository;
    private final String ttlDurationConfig;

    // Wstrzykiwanie zależności przez konstruktor to obecnie najlepsza praktyka w Springu
    public UrlCleanerService(
            LinkRepository linkRepository,
            @Value("${app.cleaner.ttl-duration}") String ttlDurationConfig) {
        this.linkRepository = linkRepository;
        this.ttlDurationConfig = ttlDurationConfig;
    }

    // Ta metoda odpali się automatycznie na podstawie wartości z application.properties
    @Scheduled(fixedRateString = "${app.cleaner.cron-rate-ms}")
    public void purgeOldLinks() {
        log.info("=== [JANITOR] ROZPOCZYNAM SKANOWANIE BAZY DANYCH ===");

        // Zamiana "PT1M" (lub innej wartości ISO) na obiekt czasu i wyliczenie progu
        Duration ttl = Duration.parse(ttlDurationConfig);
        Instant thresholdDate = Instant.now().minus(ttl);

        log.info("[JANITOR] Próg usuwania (TTL: {}): Usuwam wpisy starsze niż {}", ttlDurationConfig, thresholdDate);

        List<Link> allLinks = linkRepository.findAll();
        int deletedCount = 0;

        for (Link link : allLinks) {
            // Klasa Link ma metodę getExpiryDate().
            if (link.getExpiryDate() != null && link.getExpiryDate().isBefore(thresholdDate)) {
                log.info("[USUWANIE] Kod: '{}' | Link: '{}' przekroczył próg czasowy.",
                        link.getShortCode(), link.getLongUrl());

                linkRepository.delete(link);
                deletedCount++;
            }
        }

        log.info("=== [JANITOR] ZAKOŃCZONO CZYSZCZENIE. Usunięto {} starych wpisów ===", deletedCount);
    }
}
