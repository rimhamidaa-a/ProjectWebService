package com.example.ExamProjectService.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.util.List;

@Entity // Indique que c'est une entité JPA
@Data   // Génère Getters, Setters, toString, equals, hashCode (Lombok)
public class Evaluation {





    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    @Size(max=50)

    @Size(max = 50) // Longueur max de 50 caractères
    private String nomEvaluateur;

    @Size(max = 255) // Longueur max de 255 caractères
    private String commentaire;

    // Contrainte pour la note (0, 1, 2, ou 3 étoiles)
    @Min(0)
    @Max(3)
    private Integer note;

    // Liste des URLs/chemins des photos des plats
    @ElementCollection
    private List<String> photosPlats;

    // Relation Many-to-One avec Restaurant
    // 'fetch = FetchType.LAZY' pour éviter de charger toutes les évaluations
    // d'un coup sauf si explicitement demandé.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id") // Clé étrangère dans la table Evaluation
    private Restaurant restaurant;
}