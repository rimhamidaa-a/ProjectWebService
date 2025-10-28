package com.example.ExamProjectService.Repository;

import com.example.ExamProjectService.model.Evaluation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EvaluationRepository  extends JpaRepository<Evaluation,Long > {
    // Tâche : Récupérer les évaluations par mot-clé (insensible à la casse)
    List<Evaluation> findByCommentaireContainingIgnoreCase(String keyword);

    // Tâche : Récupérer les évaluations par nom d'évaluateur
    List<Evaluation> findByNomEvaluateur(String nomEvaluateur);
}
