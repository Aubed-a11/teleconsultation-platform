# TeleConsult — version enrichie

Cette version remplace Spring Cloud Gateway par Nginx, ajoute OpenFeign entre Appointment et Doctor, renforce les événements Kafka, ajoute un microservice Spring AI indépendant et documente les Design Patterns.

## Prérequis
- JDK 21 (ou compatible avec la configuration Maven)
- Maven 3.9+
- Docker Desktop avec Docker Compose
- Node.js 20+
- Une clé API OpenAI uniquement pour appeler l'assistant IA

## 1. Démarrer l'infrastructure
À la racine du projet :
```bash
docker compose up -d postgres kafka nginx
docker compose ps
```
PostgreSQL écoute sur 5433, Kafka sur 9092 et Nginx sur 8090. Ne lancez pas un ancien API Gateway sur 8090 en parallèle.

## 2. Démarrer les microservices (cinq terminaux)
Windows CMD — exécuter chaque paire de commandes dans un terminal distinct :
```cmd
cd /d auth-service
mvn spring-boot:run
```
```cmd
cd /d doctor-service
mvn spring-boot:run
```
```cmd
cd /d appointment-service
mvn spring-boot:run
```
```cmd
cd /d notification-service
mvn spring-boot:run
```
```cmd
cd /d ai-service
mvn spring-boot:run
```
Pour l'IA, définir `OPENAI_API_KEY` avant le démarrage si l'endpoint assistant doit être utilisé :
```cmd
set OPENAI_API_KEY=VOTRE_CLE
```
Sans clé réelle, le service peut démarrer avec la valeur de démonstration, mais les appels au modèle échoueront. Ne commitez jamais une clé API.

## 3. Démarrer le frontend
```cmd
cd /d frontend
npm install
npm run dev
```
Vite écoute sur `http://localhost:5174`; l'API publique est `http://localhost:8090`.

## 4. Vérifications
```cmd
curl http://localhost:8081/actuator/health
curl http://localhost:8082/actuator/health
curl http://localhost:8083/actuator/health
curl http://localhost:8084/actuator/health
curl http://localhost:8085/actuator/health
curl http://localhost:8090/nginx-health
curl -i -H "Origin: http://localhost:5174" http://localhost:8090/api/doctors
```
Assistant IA :
```cmd
curl -X POST http://localhost:8090/api/ai/assistant -H "Content-Type: application/json" -d "{"question":"Comment préparer une téléconsultation ?"}"
```

## 5. Tests Maven
Dans chaque service :
```cmd
mvn test
```

## Architecture et patterns
Voir `docs/architecture/README.md` et `docs/design-patterns/README.md`.

## Limites et sécurité
Prototype pédagogique, non certifié pour des données médicales réelles. Le jeton Auth existant reste un jeton de démonstration Base64, pas un JWT signé. Les rôles transmis à l'inscription ne doivent pas être librement choisis en production. Les URLs Jitsi sont des liens de démonstration. Les événements Kafka sont publiés après persistance sans Outbox transactionnel. Prévoir JWT/OIDC, autorisations, audit, chiffrement, consentement, politique de conservation, Outbox, DLQ, observabilité et revue sécurité avant tout usage réel.
