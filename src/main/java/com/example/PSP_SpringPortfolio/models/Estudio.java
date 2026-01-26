package com.example.PSP_SpringPortfolio.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "estudios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Estudio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String institution;
    @Column(columnDefinition = "TEXT")
    private String description;
    @Column(name = "start_date")
    private Date start;
    @Column(name = "end_date")
    private Date end;
}
