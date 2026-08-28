package soulup.chalengeecopulse.model;

import java.time.LocalDateTime;

public class UserMission {
    private Long id;
    private Long userId;
    private Long missionId;
    private int progress;
    private boolean completed;
    private LocalDateTime completedAt;

    public UserMission() { }

    public UserMission(Long id, Long userId, Long missionId, int progress, boolean completed,
                       LocalDateTime completedAt) {
        this.id = id;
        this.userId = userId;
        this.missionId = missionId;
        this.progress = progress;
        this.completed = completed;
        this.completedAt = completedAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Long getMissionId() { return missionId; }
    public void setMissionId(Long missionId) { this.missionId = missionId; }
    public int getProgress() { return progress; }
    public void setProgress(int progress) { this.progress = progress; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }
}
