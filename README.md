# Kafka Spring Cloud Stream – Producer & Consumer avec Docker

Ce projet démontre une implémentation complète de **Apache Kafka** avec **Spring Boot et Spring Cloud Stream**, en utilisant **Docker** pour l’orchestration de Kafka et Zookeeper.  
Il illustre la communication **Producer → Kafka → Consumer**, aussi bien via la **console Kafka** que via une **API REST Spring Boot**.

---

## 📁 Structure du projet

.
├── src/
├── screenshots/
│ ├── Capture-1.PNG
│ ├── consumer-producer-2.PNG
│ ├── localhost8080-3.PNG
│ └── 4.PNG
├── docker-compose.yml
├── pom.xml
└── README.md


---

## 🖼️ 1. Vérification des conteneurs Kafka et Zookeeper

![Docker Kafka Containers](screenshots/1.PNG)

### Description
Cette capture d’écran montre l’environnement Docker en cours d’exécution. Les conteneurs **Zookeeper** et **Kafka Broker** sont démarrés avec succès, ce qui garantit la disponibilité du système de messagerie Kafka.  
Le broker Kafka expose le port `9092`, permettant aux producers et consumers (console Kafka et application Spring Boot) de communiquer correctement.  
La présence du groupe **kafka-spring-cloud-stream** confirme que l’application Spring Boot est bien lancée et connectée à Kafka.  
Les indicateurs de ressources (CPU et mémoire) montrent un fonctionnement stable de l’infrastructure.
---

## 🖼️ 2. Kafka Console – Consumer & Producer (CLI)

![Kafka Console Producer Consumer](screenshots/2.PNG)

### Description

Cette capture illustre l’utilisation des outils **Kafka Console** directement depuis le conteneur Docker du broker.  
Après vérification des conteneurs avec `docker ps`, un **consumer Kafka** est lancé sur le topic `R2` à l’aide de la commande `kafka-console-consumer`.  
Un **producer Kafka** est ensuite exécuté sur le même topic via `kafka-console-producer`, permettant l’envoi manuel de messages.  
Les messages saisis par le producer sont immédiatement reçus et affichés par le consumer, confirmant le bon fonctionnement du mécanisme **Producer → Kafka → Consumer**.


### 🖼️ 3. Intégration Spring Boot avec Spring Cloud Stream et Kafka
![Kafka Console ](screenshots/3.PNG)

Cette capture montre l’exécution de l’application **Spring Boot** dans l’IDE, connectée au broker Kafka déployé via Docker.  
Les logs affichés confirment l’initialisation correcte du **producer Kafka** et la création du canal Spring Cloud Stream associé au topic `R2`.  
La présence du message indiquant qu’un subscriber est attaché au canal démontre que la liaison entre l’application Spring Boot et Kafka est fonctionnelle.  
En parallèle, la console Kafka affiche la réception de messages JSON, validant ainsi la communication complète entre l’application et le broker Kafka.


### 🖼️ Publication de messages Kafka via API REST
![Kafka Console ](screenshots/4.PNG)

Cette capture illustre l’envoi d’un message vers Kafka à travers un **endpoint REST** exposé par l’application Spring Boot.  
L’appel HTTP effectué depuis le navigateur déclenche la publication d’un message sur le topic Kafka `R2`.  
Les paramètres fournis dans l’URL sont transformés en un message **JSON**, qui est ensuite envoyé au broker Kafka via Spring Cloud Stream.  
L’affichage du message JSON dans le navigateur confirme que la requête a été traitée avec succès et que la chaîne **REST → Kafka → Consumer** est pleinement fonctionnelle.