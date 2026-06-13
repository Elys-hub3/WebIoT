# 🐐🐑 Plateforme IoT d’Élevage Intelligent

## 📌 Conception et Implémentation d’une plateforme IoT à microservices pour l’élevage intelligent des caprins et ovins

Cette application est une plateforme IoT basée sur une architecture **microservices** permettant le **monitoring en temps réel des caprins et ovins**, ainsi que la **gestion des éleveurs** via une interface web.

Elle combine des technologies modernes de développement backend, frontend et IoT afin d’assurer la collecte, le traitement et la visualisation des données en temps réel.

---

## 🚀 Objectifs du projet

- Suivi en temps réel des animaux (caprins et ovins)
- Collecte des données IoT via capteurs connectés
- Gestion des éleveurs et de leurs troupeaux
- Visualisation des données sur une interface web dynamique
- Architecture scalable basée sur les microservices
- Communication temps réel via MQTT

---

## 🧱 Architecture du système

Le système est basé sur une architecture **microservices distribuée** :

- 🌐 **Frontend Web**
- ⚙️ **Backend FastAPI (services IoT et monitoring)**
- ☕ **Backend Spring Boot (gestion métier et éleveurs)**
- 🗄️ **Base de données MongoDB (données IoT)**
- 🗄️ **Base de données MySQL (données métier)**
- 📡 **Broker MQTT (Eclipse Mosquitto)**
- 🌍 **Reverse Proxy Nginx**

---

## 🧩 Microservices

### 🔹 Service de gestion des éleveurs (Spring Boot)
- Gestion des utilisateurs (éleveurs)
- Gestion des troupeaux
- Authentification et autorisation
- API REST sécurisée

---

### 🔹 Service IoT & Monitoring (FastAPI)
- Réception des données capteurs via MQTT
- Traitement des données en temps réel
- Stockage dans MongoDB
- API REST pour la consultation des données

---

### 🔹 Broker MQTT (Eclipse Mosquitto)
- Communication entre capteurs et backend
- Publication/abonnement aux données IoT
- Transmission des mesures en temps réel

---

## 💻 Frontend (Vue.js)

Interface web permettant :

- 📊 Visualisation des données en temps réel
- 🐐 Suivi des animaux
- 👨‍🌾 Gestion des éleveurs
- 📈 Tableaux de bord interactifs
- 🔔 Notifications en temps réel

---

## 🗄️ Bases de données

### MongoDB
- Données IoT (capteurs, mesures, historique)

### MySQL
- Données utilisateurs
- Éleveurs
- Gestion métier

---

## 🌐 Nginx

- Reverse proxy
- Routage vers les microservices
- Gestion des requêtes frontend/backend

---

## 📡 Communication IoT

- Protocole : **MQTT**
- Broker : **Eclipse Mosquitto**
- Mode : publish / subscribe
- Données transmises :
  - Température
  - Humidité
  - Localisation
  - État des animaux

---

## 🛠️ Technologies utilisées

| Couche | Technologies |
|--------|-------------|
| Frontend | Vue.js |
| Backend IoT | FastAPI (Python) |
| Backend métier | Spring Boot (Java) |
| Base de données | MongoDB, MySQL |
| IoT Communication | MQTT, Eclipse Mosquitto |
| Proxy | Nginx |
| Architecture | Microservices |

---

## ⚙️ Installation et exécution

### 📦 Prérequis
- Docker & Docker Compose
- Node.js
- Java 17+
- Python 3.10+
- MQTT (Mosquitto)

---

### 🚀 Lancement avec Docker

```bash
docker-compose up --build
````

---

### 💻 Frontend

```bash
cd frontend
npm install
npm run dev
```

---

### ⚙️ Backend Spring Boot

```bash
cd spring-service
mvn spring-boot:run
```

---

### ⚙️ Backend FastAPI

```bash
cd fastapi-service
pip install -r requirements.txt
uvicorn main:app --reload
```

---

## 📊 Fonctionnalités principales

* Monitoring en temps réel des animaux 🐐🐑
* Collecte automatique des données IoT 📡
* Gestion des éleveurs 👨‍🌾
* Tableaux de bord interactifs 📊
* Architecture distribuée scalable ⚙️

---

## 🔐 Sécurité

* Authentification des utilisateurs
* Sécurisation des API REST
* Isolation des microservices
* Communication MQTT contrôlée

---

## 📈 Perspectives d’évolution

* Intégration IA pour prédiction des maladies
* Alertes intelligentes (SMS / Email)
* Application mobile
* Analyse prédictive des performances d’élevage
* Géolocalisation des troupeaux

---

## 👨‍💻 Auteur

Projet réalisé dans le cadre de la conception d’une plateforme IoT intelligente pour l’élevage.

---

## 📜 Licence

Ce projet est académique et peut être adapté ou étendu selon les besoins.

```

