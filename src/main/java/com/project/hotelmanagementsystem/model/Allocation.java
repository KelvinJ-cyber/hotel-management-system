package com.project.hotelmanagementsystem.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Allocation {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    private Guest guest;

    @ManyToOne
    private Room room;

    @OneToOne
    private Payment payment;

    private LocalDate checkInDate;


}
