# 👤 Utilisateur Service

Microservice de gestion des utilisateurs dans le cadre d'un système de bibliothèque.

## 🏗️ Architecture

Ce service fait partie d'un système de 3 microservices :
- **livre-service** → port 8081
- **utilisateur-service** (ce service) → port 8082
- **emprunt-service** → port 8083

## 🛠️ Technologies utilisées

- Java 17
- Spring Boot 3.2
- Spring Data JPA
- H2 Database
- Lombok
- RabbitMQ (consommateur)
- Docker
- GitHub Actions CI/CD

## 📋 Endpoints

| Méthode | URL | Description |
|---|---|---|
| GET | /api/utilisateurs | Liste tous les utilisateurs |
| GET | /api/utilisateurs/{id} | Récupère un utilisateur |
| POST | /api/utilisateurs | Crée un utilisateur |
| PUT | /api/utilisateurs/{id} | Modifie un utilisateur |
| DELETE | /api/utilisateurs/{id} | Supprime un utilisateur |
| GET | /api/utilisateurs/{id}/actif | Vérifie si actif |

## 🐰 RabbitMQ — Communication asynchrone

Ce service **consomme** les messages envoyés par `emprunt-service` :
- Queue : `emprunt.notification.queue`
- Exchange : `bibliotheque.exchange`
- Routing Key : `emprunt.created`

## 🚀 Lancer le service

### En local
```bash
mvn spring-boot:run
```

### Avec Docker
```bash
docker-compose up
```

## 🧪 Exemple de requête

### Créer un utilisateur
```json
POST http://localhost:8082/api/utilisateurs
{
    "nom": "Diallo",
    "prenom": "Mamadou",
    "email": "mamadou@gmail.com",
    "telephone": "771234567",
    "actif": true
}
```

## 🐳 Image Docker

```bash
docker pull salioudieng/utilisateur-service:latest
```

## ⚙️ CI/CD

Le pipeline GitHub Actions :
1. Build avec Maven
2. Création de l'image Docker
3. Push automatique sur DockerHub