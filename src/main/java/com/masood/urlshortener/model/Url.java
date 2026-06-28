package com.masood.urlshortener.model;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
// @Entity tells Spring: this class = a database table
@Entity
@Table(name = "urls")
@Data // Lombok: auto-generates getters, setters, toString
public class Url {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
@Column(name = "short_code", unique = true, nullable = false)
private String shortCode;
@Column(name = "long_url", nullable = false, columnDefinition = "TEXT")
private String longUrl;
@Column(name = "click_count")
private int clickCount = 0;
@Column(name = "created_at")
private LocalDateTime createdAt = LocalDateTime.now();
}