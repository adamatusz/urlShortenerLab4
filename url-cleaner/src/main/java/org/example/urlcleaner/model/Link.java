package org.example.urlcleaner.model;

import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;
import java.time.Instant;

@Table("links") // Klasa to tabela w keyspace
public class Link {

    @PrimaryKey("short_code") // shortCode staje się unikalnym kluczem głównym (Partition Key)
    private String shortCode;

    private String longUrl;
    private Instant expiryDate;

    // --- GETTERY I SETTERY ---
    public String getShortCode() { return shortCode; }
    public void setShortCode(String shortCode) { this.shortCode = shortCode; }

    public String getLongUrl() { return longUrl; }
    public void setLongUrl(String longUrl) { this.longUrl = longUrl; }

    public Instant getExpiryDate() { return expiryDate; }
    public void setExpiryDate(Instant expiryDate) { this.expiryDate = expiryDate; }
}
