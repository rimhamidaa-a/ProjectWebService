package com.example.ExamProjectService.DTO;

// Dans le package dto
import com.example.ExamProjectService.model.Evaluation;
import com.example.ExamProjectService.model.Restaurant;
import lombok.Data;
import java.util.List;

@Data
public class RestaurantDTO {
    private Long id;
    private String nom;
    private String adresse;
    private String imageRestaurant;
    // La propriété calculée requise
    private double moyenne;
    private List<Evaluation> evaluations;

    // Constructeur pour mapper l'entité à ce DTO
    public RestaurantDTO(Restaurant restaurant, double moyenne) {
        this.id = restaurant.getId();
        this.nom = restaurant.getNom();
        this.adresse = restaurant.getAdresse();
        this.imageRestaurant = restaurant.getImageRestaurant();
        this.evaluations = restaurant.getEvaluations();
        this.moyenne = moyenne;
    }
}