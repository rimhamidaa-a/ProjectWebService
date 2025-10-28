package com.example.ExamProjectService.Repository;// Dans le package repository
import com.example.ExamProjectService.model.Restaurant; // Assurez-vous d'avoir cet import
import org.springframework.data.jpa.repository.JpaRepository;
// L'import de org.springframework.data.repository.Repository est inutile ici.

public interface RestaurantRepository extends JpaRepository<Restaurant ,Long>  {
    // C'est maintenant correct : Gère l'entité Restaurant, avec un ID de type Long.
}