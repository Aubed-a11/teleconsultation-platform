# Architecture cible — TeleConsult

## Entrée HTTP
- Nginx écoute sur `localhost:8090` et remplace Spring Cloud Gateway.
- Nginx route `/api/auth/**` vers Auth (8081), `/api/doctors/**` vers Doctor (8082), `/api/appointments/**` vers Appointment (8083), `/api/notifications/**` vers Notification (8084), `/api/ai/**` vers AI (8085).
- Le frontend Vite est configuré sur 5174. 5173 et 5174 sont autorisés par Nginx.

## Communications
- Synchrone : Appointment Service appelle Doctor Service via OpenFeign pour vérifier qu'un médecin existe avant la réservation.
- Asynchrone : Appointment Service publie les événements `appointment.created` et `appointment.status.changed`; Notification Service les consomme avec Kafka.
- Une publication Kafka après sauvegarde DB n'est pas atomique. Pour une fiabilité de production, ajouter un Transactional Outbox et une stratégie de retry/DLQ.

## Services et ports
| Service | Port | Base |
|---|---:|---|
| Auth | 8081 | auth_db |
| Doctor | 8082 | doctor_db |
| Appointment | 8083 | appointment_db |
| Notification | 8084 | notification_db |
| AI | 8085 | aucune pour ce prototype |
| Nginx | 8090 | — |
| PostgreSQL | 5433 | — |
| Kafka | 9092 | — |

Les services Spring sont lancés localement avec Maven; PostgreSQL, Kafka et Nginx sont lancés avec Docker Compose. Dans Docker Desktop, Nginx joint les services locaux via `host.docker.internal`.
