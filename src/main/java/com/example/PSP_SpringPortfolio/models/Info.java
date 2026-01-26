package com.example.PSP_SpringPortfolio.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "info")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Info {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(columnDefinition = "TEXT")
    private String description;
    @Column(name = "photourl")
    private String photoUrl;
    private String email;
    @Column(name = "linkedinurl")
    private String linkedinUrl;
    @Column(name = "githuburl")
    private String githubUrl;
}
