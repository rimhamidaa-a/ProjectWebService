# 🍽️ API de Gestion des Restaurants – Guide Michelin

Ce projet est une API REST développée en **Spring Boot** pour le compte du Guide Michelin. L'objectif est de gérer les restaurants et leurs évaluations, tout en respectant des règles d'authentification basées sur **JWT** et des rôles utilisateurs.

## 🚀 Fonctionnalités principales

### ✅ Restaurants
- Récupérer tous les restaurants (avec la moyenne des évaluations)
- Récupérer un restaurant par ID
- Créer un restaurant (*ADMIN seulement*)
- Mettre à jour nom et adresse d'un restaurant
- Gérer l'image d'un restaurant via **MinIO** (serveur de stockage d’objets)

### ✅ Evaluations
- Ajouter une évaluation à un restaurant (USER ou ADMIN)
- Supprimer une évaluation (ADMIN ou auteur)
- Chercher des évaluations par mots-clés
- Récupérer toutes les évaluations d’un utilisateur authentifié

> La moyenne des évaluations d’un restaurant est retournée sous la propriété `moyenne` dans les réponses.

---

## 🔐 Authentification & Rôles

- Utilisation de **JWT** via un provider compatible **OpenID Connect**
- Deux rôles existent :
  - `USER` : peut créer et modifier ses propres évaluations
  - `ADMIN` : droits complets (CRUD restaurants, toutes évaluations)

### 👤 Utilisateurs de test
| Nom           | Email                          | Password            | Rôle  |
|---------------|--------------------------------|---------------------|-------|
| Lucien Bramard | lucien.bramard@michelin.fr     | lasecuriteavantout  | USER  |
| Noël Flantier | noel.flantier@michelin.fr       | cestbeaulhiver      | ADMIN |

Le rôle est intégré dans le **token JWT** et vérifié dans les contrôleurs pour l'accès aux routes.

---

## 🧪 Tests

- Tests unitaires réalisés avec **JUnit 5** et **Mockito**.
- Mock des dépendances grâce à **@MockBean**.


---

## 📄 Documentation Swagger

Une documentation Swagger est exposée via :
http://localhost:8080/restaurants/1/image
