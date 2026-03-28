package com.rohan.metro.entity;


import jakarta.persistence.*;

@Entity
@Table(name="connection")
public class Connection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String line; // RED, BLUE, GREEN
    private String fromStation;
    private String toStation;
    private int distance;

    public Connection() {}
    public Connection(String fromStation, String toStation, int distance, String line) {
        this.fromStation = fromStation;
        this.toStation = toStation;
        this.distance = distance;
        this.line = line;
    }

    public String getLine() { return line; }
    public void setLine(String line) { this.line = line; }

    public int getId() { return id; }
    public String getFromStation() { return fromStation; }
    public String getToStation() { return toStation; }
    public int getDistance() { return distance; }
    public void setId(int id) { this.id = id; }
    public void setFromStation(String fromStation) { this.fromStation = fromStation; }
    public void setToStation(String toStation) { this.toStation = toStation; }
    public void setDistance(int distance) { this.distance = distance; }
}