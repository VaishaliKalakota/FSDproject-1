package com.mining.entity;

import javax.persistence.*;

@Entity
@Table(name = "mine_site")
public class MineSite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto-increment primary key
    @Column(name = "mine_id")
    private int mineId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    // Enum for mine status
    public enum Status {
        ACTIVE,
        INACTIVE
    }

    // Default constructor (required by Hibernate)
    public MineSite() {}

    // Parameterized constructor (optional, for easier object creation)
    public MineSite(String name, String location, Status status) {
        this.name = name;
        this.location = location;
        this.status = status;
    }

    // Getters and setters
    public int getMineId() {
        return mineId;
    }

    public void setMineId(int mineId) {
        this.mineId = mineId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "MineSite{" +
                "mineId=" + mineId +
                ", name='" + name + '\'' +
                ", location='" + location + '\'' +
                ", status=" + status +
                '}';
    }
}
