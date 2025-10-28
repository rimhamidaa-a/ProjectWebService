package com.example.ExamProjectService.Service;

// Dans le package service
import com.example.ExamProjectService.DTO.RestaurantDTO;
import com.example.ExamProjectService.Repository.RestaurantRepository;
import com.example.ExamProjectService.exception.ResourceNotFoundException;
import com.example.ExamProjectService.model.Evaluation;
import com.example.ExamProjectService.model.Restaurant;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    // --- LOGIQUE DE CALCUL DE LA MOYENNE ---
    private double calculerMoyenne(Restaurant restaurant) {
        List<Evaluation> evaluations = restaurant.getEvaluations();

        if (evaluations == null || evaluations.isEmpty()) {
            return -1.0; // Retourne -1 si aucune évaluation (comme requis)
        }

        // Calcule la somme des notes et divise par le nombre d'évaluations
        double sommeNotes = evaluations.stream()
                .mapToInt(Evaluation::getNote)
                .sum();

        // Arrondit à deux décimales pour la clarté
        double moyenne = sommeNotes / evaluations.size();
        return Math.round(moyenne * 100.0) / 100.0;
    }

    // Récupérer un restaurant par ID (retourne le DTO avec la moyenne)
    public RestaurantDTO getRestaurantById(Long id) {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant non trouvé avec l'ID: " + id));

        double moyenne = calculerMoyenne(restaurant);
        return new RestaurantDTO(restaurant, moyenne);
    }

    // Récupérer tous les restaurants (retourne une liste de DTOs)
    public List<RestaurantDTO> getAllRestaurants() {
        return restaurantRepository.findAll().stream()
                .map(restaurant -> new RestaurantDTO(restaurant, calculerMoyenne(restaurant)))
                .collect(Collectors.toList());
    }

    // Créer un restaurant (ADMIN)
    public Restaurant createRestaurant(Restaurant restaurant) {
        // Validation des contraintes de taille par JPA, mais on peut ajouter
        // une validation ici si besoin.
        return restaurantRepository.save(restaurant);
    }

    // Mettre à jour le nom et l'adresse
    public Restaurant updateRestaurant(Long id, Restaurant updateDetails) {
        Restaurant existingRestaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant à mettre à jour non trouvé avec l'ID: " + id));

        existingRestaurant.setNom(updateDetails.getNom());
        existingRestaurant.setAdresse(updateDetails.getAdresse());

        return restaurantRepository.save(existingRestaurant);
    }
}