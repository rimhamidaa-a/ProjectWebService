package com.example.ExamProjectService.Service;// Dans le package service
import com.example.ExamProjectService.Repository.EvaluationRepository;
import com.example.ExamProjectService.Repository.RestaurantRepository;
import com.example.ExamProjectService.model.Evaluation;
import com.example.ExamProjectService.model.Restaurant;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class EvaluationService {

    private final EvaluationRepository evaluationRepository;
    private final RestaurantRepository restaurantRepository;

    public EvaluationService(EvaluationRepository evaluationRepository, RestaurantRepository restaurantRepository) {
        this.evaluationRepository = evaluationRepository;
        this.restaurantRepository = restaurantRepository;
    }

    // Ajouter une évaluation à un restaurant
    public Evaluation addEvaluation(Long restaurantId, Evaluation evaluation, String nomEvaluateur) {
        Optional<Restaurant> optionalRestaurant = restaurantRepository.findById(restaurantId);

        if (optionalRestaurant.isPresent()) {
            evaluation.setRestaurant(optionalRestaurant.get());
            evaluation.setNomEvaluateur(nomEvaluateur); // Assigner l'évaluateur (nom d'utilisateur)
            return evaluationRepository.save(evaluation);
        }
        return null; // Retourne null si le restaurant n'existe pas
    }

    // Supprimer une évaluation
    public boolean deleteEvaluation(Long evaluationId) {
        if (evaluationRepository.existsById(evaluationId)) {
            evaluationRepository.deleteById(evaluationId);
            return true;
        }
        return false; // Évaluation non trouvée
    }

    // Récupérer les évaluations en fonction d'un mot-clé
    public List<Evaluation> findEvaluationsByKeyword(String keyword) {
        // Nécessite la méthode 'findByCommentaireContainingIgnoreCase' dans EvaluationRepository
        return evaluationRepository.findByCommentaireContainingIgnoreCase(keyword);
    }

    // Récupérer toutes les évaluations créées par un utilisateur
    public List<Evaluation> findEvaluationsByUser(String nomEvaluateur) {
        // Nécessite la méthode 'findByNomEvaluateur' dans EvaluationRepository
        return evaluationRepository.findByNomEvaluateur(nomEvaluateur);
    }
}