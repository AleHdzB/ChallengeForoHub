package com.foro.model;

import jakarta.persistence.*;

@Entity
@Table(name = "topics")
public class Topic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String message;
    private String course;
    private String author;

    public Topic() {}

    public Topic(String title, String message, String course, String author) {
        this.title = title;
        this.message = message;
        this.course = course;
        this.author = author;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getMessage() { return message; }
    public String getCourse() { return course; }
    public String getAuthor() { return author; }

    public void setTitle(String title) { this.title = title; }
    public void setMessage(String message) { this.message = message; }
    public void setCourse(String course) { this.course = course; }
    public void setAuthor(String author) { this.author = author; }
}
