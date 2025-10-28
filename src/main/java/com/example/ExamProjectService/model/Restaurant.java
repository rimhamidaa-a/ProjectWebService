package com.example.ExamProjectService.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.util.List;

@Entity // Indique que c'est une entité JPA
@Data   // Génère Getters, Setters, toString, equals, hashCode (Lombok)
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(max = 90) // Longueur max de 90 caractères
    private String nom;

    @Size(max = 255) // Longueur max de 255 caractères
    private String adresse;

    // Relation One-to-Many avec Evaluation
    // CascadeType.ALL signifie que si le Restaurant est supprimé,
    // toutes ses évaluations associées le sont aussi.
    @OneToMany(mappedBy = "restaurant", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Evaluation> evaluations;

    private String imageRestaurant; // URL ou chemin de l'image
}
