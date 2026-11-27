RoomBooking API
Description
RoomBooking API est une application de réservation de salles développée avec Spring Boot.

L'objectif est de permettre à des utilisateurs authentifiés de consulter, créer, modifier et supprimer des réservations de salles tout en respectant plusieurs règles métier garantissant la cohérence des données.

Fonctionnalités
Gestion des utilisateurs
Création d'un utilisateur
Consultation des utilisateurs
Modification d'un utilisateur
Suppression d'un utilisateur
Gestion des salles
Création d'une salle
Consultation des salles
Modification d'une salle
Suppression d'une salle
Gestion des réservations
Création d'une réservation
Consultation des réservations
Modification d'une réservation
Suppression d'une réservation
Authentification
Inscription d'un utilisateur
Connexion d'un utilisateur
Génération d'un token JWT
Documentation API
Documentation automatique avec Swagger OpenAPI
Technologies utilisées
Java 17
Spring Boot
Spring Data JPA
Spring Security
JWT
MySQL
Maven
Swagger OpenAPI
Lombok
Architecture du projet
src/main/java/com/ece/roombooking

├── controller
├── service
├── repository
├── model
├── security
├── dto
├── config
└── RoombookingApplication
Modèle de données
User
id
name
email
password
role
Room
id
name
capacity
location
Reservation
id
startDate
endDate
status
user
room
Relations
User (1) -------- (*) Reservation (*) -------- (1) Room
Un utilisateur peut effectuer plusieurs réservations.
Une salle peut recevoir plusieurs réservations.
Une réservation est associée à un seul utilisateur.
Une réservation est associée à une seule salle.
Règles métier
RG1
Une salle ne peut pas être réservée deux fois sur un même créneau horaire.

RG2
La date de fin d'une réservation doit être postérieure à la date de début.

RG3
Une réservation annulée ne peut plus être modifiée.

Configuration de la base de données
Créer la base :

CREATE DATABASE roombooking_db;
Configuration dans :

application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/roombooking_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
Lancement du projet
Cloner le projet
git clone <repository-url>
Ouvrir le projet avec IntelliJ IDEA

Installer les dépendances Maven

Vérifier la configuration MySQL

Lancer :

RoombookingApplication.java
Swagger
Une fois l'application démarrée :

http://localhost:8080/swagger-ui.html
Swagger permet de tester :

AuthController
UserController
RoomController
ReservationController
Authentification JWT
Inscription
POST /auth/register
Connexion
POST /auth/login
Un token JWT est généré après authentification.

Endpoints principaux
Users
GET /users
GET /users/{id}
POST /users
PUT /users/{id}
DELETE /users/{id}
Rooms
GET /rooms
GET /rooms/{id}
POST /rooms
PUT /rooms/{id}
DELETE /rooms/{id}
Reservations
GET /reservations
GET /reservations/{id}
POST /reservations
PUT /reservations/{id}
DELETE /reservations/{id}
Auteur
Projet réalisé dans le cadre du module :

API REST avec Spring Boot

Mise a jour du porjet