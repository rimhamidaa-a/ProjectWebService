// Dans le package test.service

import com.example.ExamProjectService.DTO.RestaurantDTO;
import com.example.ExamProjectService.Repository.RestaurantRepository;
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
public class RestaurantServiceTest {

    @Mock
    private RestaurantRepository restaurantRepository;

    @InjectMocks
    private RestaurantService restaurantService;

    // PATH DE VÉRIFICATION 1 : Calcul de la moyenne avec évaluations
    @Test
    void getRestaurantById_withEvaluations_shouldCalculateAverage() {
        // GIVEN: Restaurant avec deux évaluations (Note 1 et Note 3)
        Restaurant restaurant = new Restaurant();
        restaurant.setId(1L);

        Evaluation eval1 = new Evaluation(); eval1.setNote(1);
        Evaluation eval2 = new Evaluation(); eval2.setNote(3);
        restaurant.setEvaluations(Arrays.asList(eval1, eval2)); // Somme = 4

        when(restaurantRepository.findById(1L)).thenReturn(Optional.of(restaurant));

        // WHEN: Appel du service
        RestaurantDTO dto = restaurantService.getRestaurantById(1L);

        // THEN: La moyenne doit être (1 + 3) / 2 = 2.0
        assertEquals(2.0, dto.getMoyenne(), "La moyenne doit être calculée correctement.");
    }

    // PATH DE VÉRIFICATION 2 : Calcul de la moyenne sans évaluation
    @Test
    void getRestaurantById_withoutEvaluations_shouldReturnMinusOne() {
        // GIVEN: Restaurant sans évaluations
        Restaurant restaurant = new Restaurant();
        restaurant.setId(2L);
        restaurant.setEvaluations(Collections.emptyList());

        when(restaurantRepository.findById(2L)).thenReturn(Optional.of(restaurant));

        // WHEN: Appel du service
        RestaurantDTO dto = restaurantService.getRestaurantById(2L);

        // THEN: La moyenne doit être -1.0
        assertEquals(-1.0, dto.getMoyenne(), "La moyenne doit être -1 si aucune évaluation.");
    }

    // PATH DE VÉRIFICATION 3 : Gestion de l'erreur 404
    @Test
    void getRestaurantById_nonExistingId_shouldThrowResourceNotFoundException() {
        // GIVEN: L'ID n'existe pas
        when(restaurantRepository.findById(99L)).thenReturn(Optional.empty());

        // THEN: Une exception ResourceNotFoundException doit être levée
        assertThrows(ResourceNotFoundException.class, () -> {
            restaurantService.getRestaurantById(99L);
        }, "Doit lever une exception 404 si le restaurant n'est pas trouvé.");
    }



}