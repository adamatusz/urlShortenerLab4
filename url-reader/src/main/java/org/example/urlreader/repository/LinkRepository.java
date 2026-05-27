package org.example.urlreader.repository;

import org.example.urlreader.model.Link;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LinkRepository extends CassandraRepository<Link, String> {
    // Wszystkie metody typu save(), findById(), delete() dostajemy z automatu.
    // Metoda findByShortCode nie jest już nam potrzebna, bo shortCode to teraz ID!
}
