# 🏄 Surf Club & Course Manager — Spring Boot REST API

> Backend REST API développé avec **Java & Spring Boot** pour la gestion opérationnelle d'un club de surf (cours, moniteurs, clients et plannings).

![Java](https://img.shields.io/badge/Java-11-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-2.7.5-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Spring Data JPA](https://img.shields.io/badge/Spring_Data_JPA-Hibernate-59666C?style=for-the-badge&logo=hibernate&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-Database-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

---

## 📌 Présentation du Projet

Ce projet constitue le cœur backend d'une plateforme de réservation et de gestion pour école de surf. Il expose une API REST complète permettant de gérer les plannings de cours, l'assignation des moniteurs et le suivi des clients.

---

## 🏗️ Architecture & Structure du Code

Le projet suit une **architecture en couches (Layered Architecture)** standard Spring Boot :

```
src/main/java/com/surfclub/
├── SurfclubApplication.java          # Point d'entrée de l'application
├── controllers/                      # Contrôleurs REST
│   ├── CourseController.java         # Endpoints de gestion des cours (/api/courses)
│   └── UserController.java           # Endpoints de gestion des utilisateurs (/api/users)
├── entities/                         # Entités JPA (Mapping Objet-Relationnel)
│   ├── User.java                     # Entité Utilisateur (Moniteurs, Clients, Admins)
│   ├── Course.java                   # Entité Cours (Date, Statut, Relations Moniteur/Client)
│   └── Activity.java                 # Entité Activité / Type de session
├── repositories/                     # Couche d'accès aux données (Spring Data JPA)
│   ├── CourseRepository.java
│   └── UserRepository.java
└── services/                         # Logique métier (Business Logic Layer)
    ├── CourseService.java
    └── UserService.java
```

---

## 🗄️ Modèle de Données (Base de Données MySQL)

Le schéma relationnel défini dans `cours_manager_schema.sql` comprend :

- **Table `user`** : `id`, `username`, `password`, `role` (ADMIN / MONITEUR / CLIENT)
- **Table `course`** : `id`, `date`, `moniteur_id` (FK), `client_id` (FK), `status` (PENDING, CONFIRMED, COMPLETED)

```sql
CREATE TABLE user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL
);

CREATE TABLE course (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    date DATETIME NOT NULL,
    moniteur_id BIGINT,
    client_id BIGINT,
    status VARCHAR(50),
    FOREIGN KEY (moniteur_id) REFERENCES user(id),
    FOREIGN KEY (client_id) REFERENCES user(id)
);
```

---

## 🚀 Fonctionnalités Clés

- 🔐 **Gestion des Utilisateurs & Rôles** : Inscription, identification des moniteurs et des clients.
- 📅 **Planification des Cours** : Création de sessions de surf avec date, heure et statut.
- 🏄‍♂️ **Affectation des Moniteurs** : Liaison directe entre les moniteurs certifiés et les groupes de clients.
- 📡 **API RESTful** : Endpoints CRUD normalisés pour intégration avec frontend web ou application mobile.

---

## ⚙️ Installation & Démarrage

### Prérequis
- Java JDK 11 ou supérieur
- MySQL Server 8.0+
- Maven 3.8+

### 1. Cloner le projet
```bash
git clone https://github.com/salahABOU03/Manger-club-springBOOT.git
cd Manger-club-springBOOT
```

### 2. Configurer la base de données
Créer la base MySQL et importer le schéma :
```bash
mysql -u root -p < cours_manager_schema.sql
```

Ajuster `src/main/resources/application.properties` :
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/cours_manager_db
spring.datasource.username=root
spring.datasource.password=votre_mot_de_passe
spring.jpa.hibernate.ddl-auto=update
```

### 3. Lancer l'application
```bash
mvn spring-boot:run
```
L'API sera disponible sur : `http://localhost:8080`

---

## 👤 Auteur
**Salah Eddine Abouelkemhe** — Développeur Full-Stack & Spécialiste Java/Spring Boot
