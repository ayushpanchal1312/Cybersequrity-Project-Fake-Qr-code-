package com.example.qrdemo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class Registration {

    @Id
    @GeneratedValue
    private Long id;

    // Data from the form
    private String name;
    private String email;
    private String city;

    // Data from the device
    private String batteryLevel;
    private String location;

    private final LocalDateTime submissionTime = LocalDateTime.now();

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getBatteryLevel() { return batteryLevel; }
    public void setBatteryLevel(String batteryLevel) { this.batteryLevel = batteryLevel; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public LocalDateTime getSubmissionTime() { return submissionTime; }
}