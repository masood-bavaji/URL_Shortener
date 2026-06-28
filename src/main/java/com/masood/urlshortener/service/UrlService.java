package com.masood.urlshortener.service;
import com.masood.urlshortener.model.Url;
import com.masood.urlshortener.repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.UUID;
@Service
public class UrlService {
@Autowired
private UrlRepository urlRepository;
// Generate a short code and save to DB
public Url shortenUrl(String longUrl) {
// Generate random 6-character code from UUID
// UUID looks like: 550e8400-e29b-41d4-a716-446655440000
// We take first 6 characters: '550e84'
String shortCode = UUID.randomUUID()
.toString()
.replace("-", "")
.substring(0, 6);
// Build and save the Url object
Url url = new Url();
url.setShortCode(shortCode);
url.setLongUrl(longUrl);
return urlRepository.save(url); // INSERT INTO urls ...
}
// Find URL by short code and increment click count
public Optional<Url> getByShortCode(String shortCode) {
Optional<Url> urlOpt = urlRepository.findByShortCode(shortCode);
if (urlOpt.isPresent()) {
Url url = urlOpt.get();
url.setClickCount(url.getClickCount() + 1); // Increment
urlRepository.save(url); // UPDATE urls SET click_count=...
}
return urlOpt;
}
// Get all URLs (for dashboard)
public java.util.List<Url> getAllUrls() {
return urlRepository.findAll();
}
}