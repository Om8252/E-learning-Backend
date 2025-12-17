package com.elearn.app.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "videos")
public class Video {

    @Id
    private String videoId;

    private String title;

    @Column(name = "description", length = 1000)
    private String desc;

    private String filepath;

    private String contentType;

    @ManyToOne
    private Course course;
}
