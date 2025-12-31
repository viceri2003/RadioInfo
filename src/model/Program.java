package model;

import java.time.LocalDateTime;
import java.util.*;

public class Program {
    private final String title;
    private final String description;
    private final LocalDateTime startTime;
    private final LocalDateTime endTime;
    private final String imageUrl;

    public Program(String title, String description, LocalDateTime startTime, LocalDateTime endTime, String imageUrl) {
        this.title = title;
        this.description = description;
        this.startTime = startTime;
        this.endTime = endTime;
        this.imageUrl = imageUrl;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }
    public LocalDateTime getStartTime() {
        return startTime;
    }
    public LocalDateTime getEndTime() {
        return endTime;
    }
    public String getImageUrl() {
        return imageUrl;
    }


}
