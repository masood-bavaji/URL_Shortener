package com.masood.urlshortener.controller;
import com.masood.urlshortener.model.Url;
import com.masood.urlshortener.service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.Optional;
@RestController
@CrossOrigin(origins = "http://localhost:3000") // Allow React frontend
public class UrlController {
@Autowired
private UrlService urlService;
// POST /api/shorten {"longUrl": "https://example.com/..." }
@PostMapping("/api/shorten")
public ResponseEntity<Url> shortenUrl(@RequestBody Map<String, String> body) {
String longUrl = body.get("longUrl");
if (longUrl == null || longUrl.isEmpty()) {
return ResponseEntity.badRequest().build();
}
Url saved = urlService.shortenUrl(longUrl);
return ResponseEntity.ok(saved);
}
// GET /{shortCode} → redirect to long URL
@GetMapping("/{shortCode}")
public ResponseEntity<Void> redirect(@PathVariable String shortCode) {
Optional<Url> urlOpt = urlService.getByShortCode(shortCode);
if (urlOpt.isEmpty()) {
return ResponseEntity.notFound().build();
}
// 302 redirect to the long URL
return ResponseEntity
.status(HttpStatus.FOUND)
.header("Location", urlOpt.get().getLongUrl())
.build();
}
// GET /api/urls → return all URLs (for dashboard)
@GetMapping("/api/urls")
public ResponseEntity<?> getAllUrls() {
return ResponseEntity.ok(urlService.getAllUrls());
}
}