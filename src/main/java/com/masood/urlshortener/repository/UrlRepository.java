package com.masood.urlshortener.repository;
import com.masood.urlshortener.model.Url;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
// JpaRepository<Url, Long> gives us:
// save(), findById(), findAll(), deleteById() — all for FREE
public interface UrlRepository extends JpaRepository<Url, Long> {
// Spring auto-generates: SELECT * FROM urls WHERE short_code = ?
Optional<Url> findByShortCode(String shortCode);
}