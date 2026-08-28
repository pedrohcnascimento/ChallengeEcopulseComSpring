package soulup.chalengeecopulse.model;

import java.time.LocalDateTime;

public class User {
    private Long id;
    private String externalId;
    private String username;
    private String email;
    private int points;
    private int currentStreak;
    private LocalDateTime createdAt;

    public User() {
        this.createdAt = LocalDateTime.now();
    }

    public User(Long id, String externalId, String username, String email, int points, int currentStreak,
                LocalDateTime createdAt) {
        this.id = id;
        this.externalId = externalId;
        this.username = username;
        this.email = email;
        this.points = points;
        this.currentStreak = currentStreak;
        this.createdAt = createdAt;
    }

    public User(String externalId, String username, String email) {
        this(null, externalId, username, email, 0, 0, LocalDateTime.now());
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getExternalId() { return externalId; }
    public void setExternalId(String externalId) { this.externalId = externalId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getPoints() { return points; }
    public void setPoints(int points) { this.points = points; }
    public int getCurrentStreak() { return currentStreak; }
    public void setCurrentStreak(int currentStreak) { this.currentStreak = currentStreak; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
