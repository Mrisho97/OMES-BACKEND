package com.omes.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name = "news")
public class News {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String photo;
    private String heading;
    private String description;
    private String author;
    private String positionOfAuthor;

    @Column(name = "date_created")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "EEEE MMMM d, yyyy hh:mm a")
    private LocalDateTime dateCreated;

    @Column(name = "date_edited")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "EEEE MMMM d, yyyy hh:mm a")
    private LocalDateTime dateEdited;

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPhoto() { return photo; }
    public void setPhoto(String photo) { this.photo = photo; }

    public String getHeading() { return heading; }
    public void setHeading(String heading) { this.heading = heading; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getPositionOfAuthor() { return positionOfAuthor; }
    public void setPositionOfAuthor(String positionOfAuthor) { this.positionOfAuthor = positionOfAuthor; }

    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }

    public LocalDateTime getDateEdited() { return dateEdited; }
    public void setDateEdited(LocalDateTime dateEdited) { this.dateEdited = dateEdited; }
}
