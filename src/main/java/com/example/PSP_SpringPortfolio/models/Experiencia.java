package com.example.PSP_SpringPortfolio.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "experiencias")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Experiencia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String puesto;
    private String empresa;
    @Column(columnDefinition = "TEXT")
    private String description;
    @Column(name = "start_date")
    private Date start;
    @Column(name = "end_date")
    private Date end;
}
