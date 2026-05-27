package org.example.urlreader.controller;

import org.example.urlreader.model.Link;
import org.example.urlreader.repository.LinkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.Instant;

@RestController
@RequestMapping("/api/urls")
public class UrlReaderController {

    @Autowired
    private LinkRepository linkRepository;

    @GetMapping("/{shortCode}")
    public ResponseEntity<?> redirectToLongUrl(@PathVariable String shortCode) {
        // W Cassandrze shortCode to ID bazy, używamy wbudowanego findById()
        return linkRepository.findById(shortCode)
                .filter(link -> link.getExpiryDate().isAfter(Instant.now()))
                .map(link -> ResponseEntity.status(HttpStatus.FOUND)
                        .location(URI.create(link.getLongUrl()))
                        .build())
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
}