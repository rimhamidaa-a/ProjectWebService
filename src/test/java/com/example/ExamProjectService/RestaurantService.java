package com.example.ExamProjectService; // <-- CORRECTION 1: Ajout de la déclaration de package

import com.example.ExamProjectService.DTO.RestaurantDTO;
import com.example.ExamProjectService.Repository.RestaurantRepository;
// CORRECTION 4: Ajout de l'import manquant pour l'exception
import com.example.ExamProjectService.Service.RestaurantService;
import com.example.ExamProjectService.exception.ResourceNotFoundException;
import com.example.ExamProjectService.model.Evaluation;
import com.example.ExamProjectService.model.Restaurant;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RestaurantServiceTest {

    @Mock
    private RestaurantRepository restaurantRepository;

    @InjectMocks
    private RestaurantService restaurantService;

    // --- Path de Vérification 1 : Calcul de la moyenne (cas nominal) ---
    @Test
    void getRestaurantById_withEvaluations_shouldCalculateAverage() {
        Restaurant restaurant = new Restaurant();
        restaurant.setId(1L);

        Evaluation eval1 = new Evaluation(); eval1.setNote(1);
        Evaluation eval2 = new Evaluation(); eval2.setNote(3);
        restaurant.setEvaluations(Arrays.asList(eval1, eval2));

        // CORRECTION 2: S'assurer que Optional.of(restaurant) est utilisé
        when(restaurantRepository.findById(1L)).thenReturn(Optional.of(restaurant));

        RestaurantDTO dto = restaurantService.getRestaurantById(1L);

        assertEquals(2.0, dto.getMoyenne(), 0.01, "La moyenne doit être calculée correctement (2.0).");
        verify(restaurantRepository, times(1)).findById(1L);
    }

    // --- Path de Vérification 2 : Calcul de la moyenne (-1 si aucune évaluation) ---
    @Test
    void getRestaurantById_withoutEvaluations_shouldReturnMinusOne() {
        Restaurant restaurant = new Restaurant();
        restaurant.setId(2L);
        restaurant.setEvaluations(Collections.emptyList());

        when(restaurantRepository.findById(2L)).thenReturn(Optional.of(restaurant));

        RestaurantDTO dto = restaurantService.getRestaurantById(2L);

        assertEquals(-1.0, dto.getMoyenne(), 0.01, "La moyenne doit être -1 si aucune évaluation n'est présente.");
    }

    // --- Path de Vérification 3 : Gestion de l'erreur (Restaurant non trouvé) ---
    @Test
    void getRestaurantById_nonExistingId_shouldThrowResourceNotFoundException() {
        when(restaurantRepository.findById(99L)).thenReturn(Optional.empty()); // CORRECTION 2: S'assurer que Optional.empty() est utilisé

        // CORRECTION 3: Utilisation simplifiée de assertThrows
        assertThrows(ResourceNotFoundException.class, () -> {
            restaurantService.getRestaurantById(99L);
        });
    }

    // --- Path de Vérification 4 : Mise à jour du nom et de l'adresse ---
    @Test
    void updateRestaurant_shouldUpdateNameAndAddress() {
        // GIVEN
        Restaurant existingRestaurant = new Restaurant();
        existingRestaurant.setId(3L);
        existingRestaurant.setNom("Ancien Nom");
        existingRestaurant.setAdresse("Ancienne Adresse");

        Restaurant updateDetails = new Restaurant();
        updateDetails.setNom("Nouveau Nom");
        updateDetails.setAdresse("Nouvelle Adresse");

        when(restaurantRepository.findById(3L)).thenReturn(Optional.of(existingRestaurant));
        when(restaurantRepository.save(any(Restaurant.class))).thenAnswer(i -> i.getArguments()[0]);

        // WHEN
        Restaurant updated = restaurantService.updateRestaurant(3L, updateDetails);

        // THEN
        assertEquals("Nouveau Nom", updated.getNom());
        assertEquals("Nouvelle Adresse", updated.getAdresse());
        verify(restaurantRepository, times(1)).save(existingRestaurant);
    }
}