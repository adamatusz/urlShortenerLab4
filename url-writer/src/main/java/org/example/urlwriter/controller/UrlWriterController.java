package org.example.urlwriter.controller;

import org.example.urlwriter.model.Link;
import org.example.urlwriter.repository.LinkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.Random;

@RestController
@RequestMapping("/api/urls")
public class UrlWriterController {

    @Autowired
    private LinkRepository linkRepository;

    @PostMapping("/shorten")
    public ResponseEntity<?> shortenUrl(@RequestBody Map<String, String> request) {
        String longUrl = request.get("longUrl");
        if (longUrl == null || longUrl.isEmpty()) {
            return ResponseEntity.badRequest().body("Long URL cannot be empty");
        }

        // Unikalny kod o długości 6 znaków
        String shortCode = generateRandomCode(6);

        // Obiekt encji Cassandry
        Link link = new Link();
        link.setShortCode(shortCode);
        link.setLongUrl(longUrl);
        link.setExpiryDate(Instant.now().plus(Duration.ofHours(24))); // Link ważny 24h

        // Zapis do klastra Cassandry
        linkRepository.save(link);

        // Wygenerowany kod użytkownikowi
        return ResponseEntity.ok(Map.of("shortCode", shortCode));
    }

    // Losowego ciąg znaków (zamiast Base62)
    private String generateRandomCode(int length) {
        String characters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder sb = new StringBuilder();
        Random rd = new Random();
        for (int i = 0; i < length; i++) {
            sb.append(characters.charAt(rd.nextInt(characters.length())));
        }
        return sb.toString();
    }
}