package com.example.practice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "settings")
public class Settings {
    private Integer speed; // New field for slider speed

	  // Constructor
    public Settings() {
        this.maxImages = 5; // Default value
        this.speed = 500;    // Default speed in milliseconds

    }
    public Integer getSpeed() {
		return speed;
	}
	public void setSpeed(Integer speed) {
		this.speed = speed;
	}
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getMaxImages() {
		return maxImages;
	}

	public void setMaxImages(Integer maxImages) {
		this.maxImages = maxImages;
	}

	@Id
    private Integer id = 1;  // Static ID since we only have one settings record

    private Integer maxImages;

    // Getters and Setters
}
