package com.project.hotelmanagementsystem.model;

import jakarta.persistence.*;

@Entity
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String roomNumber;

    @Enumerated(EnumType.STRING)
    private RoomType roomType;

    private double cost;

    private boolean isOccupied = false;

    @Enumerated(EnumType.STRING)
    private Status status;

    public Room(int id, String roomNumber, RoomType roomType, double cost, boolean isOccupied, Status status) {
        this.id = id;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.cost = cost;
        this.isOccupied = isOccupied;
        this.status = status;
    }

    public Room() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Room{" +
                "id=" + id +
                ", roomNumber='" + roomNumber + '\'' +
                ", roomType=" + roomType +
                ", cost=" + cost +
                ", isOccupied=" + isOccupied +
                ", status=" + status +
                '}';
    }
}
