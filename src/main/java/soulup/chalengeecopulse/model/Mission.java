package soulup.chalengeecopulse.model;

public class Mission {
    private Long id;
    private String title;
    private String description;
    private String category;
    private int target;
    private int points;
    private boolean active;

    public Mission() {
        this.active = true;
    }

    public Mission(Long id, String title, String description, String category, int target, int points, boolean active) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.category = category;
        this.target = target;
        this.points = points;
        this.active = active;
    }

    public Mission(String title, String description, String category, int target, int points) {
        this(null, title, description, category, target, points, true);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public int getTarget() { return target; }
    public void setTarget(int target) { this.target = target; }
    public int getPoints() { return points; }
    public void setPoints(int points) { this.points = points; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
