package com.nana.meu_planner.model;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Task {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column
    String title;

    @Column
    String description;

    @Column
    LocalDate dataCreated;

    @Column
    StatusEnum status;

}