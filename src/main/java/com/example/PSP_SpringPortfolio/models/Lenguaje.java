package com.example.PSP_SpringPortfolio.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "lenguajes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(exclude = "projects")
@Builder
public class Lenguaje {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(name = "iconurl")
    private String iconUrl;
    @ManyToMany(mappedBy = "languages", fetch = FetchType.EAGER)
    private List<Proyecto> projects;
}
