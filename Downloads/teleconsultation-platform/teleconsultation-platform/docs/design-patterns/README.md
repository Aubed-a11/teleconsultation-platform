# Catalogue des Design Patterns intégrés

| Pattern | Service | Implémentation | Intérêt |
|---|---|---|---|
| Strategy | Appointment | `MeetingLinkStrategy` / `JitsiMeetingLinkStrategy` | Remplacer le fournisseur de visioconférence sans modifier le service métier. |
| State (machine à états) | Appointment | `AppointmentStatus.transitionTo` | Encadrer les transitions EN_ATTENTE → CONFIRME/ANNULE et CONFIRME → TERMINE/ANNULE; interdire les transitions invalides. |
| Specification | Doctor | `DoctorSpecifications` | Composer les critères de recherche de médecins. |
| Observer / Event-driven | Notification | `AppointmentCreatedConsumer` Kafka listener | Réagir aux événements sans couplage synchrone avec Appointment. |
| Factory | Notification | `NotificationMessageFactory` | Centraliser la création des notifications à partir des événements. |
| Adapter / Ports & Adapters | AI | `LanguageModelPort` / `SpringAiOpenAiAdapter` | Isoler Spring AI et permettre de remplacer le fournisseur de modèle. |
| Service Layer | Appointment / AI | `AppointmentApplicationService`, `AssistantService` | Isoler l'orchestration métier des contrôleurs HTTP. |
| Repository | Tous les services persistants | Interfaces Spring Data JPA | Abstraire la persistance. |

## Patterns conseillés pour les prochaines itérations
- Auth : Strategy pour plusieurs méthodes d'authentification et Factory pour leur sélection; d'abord mettre en place un vrai JWT signé, validation et autorisations serveur.
- Appointment : Saga si un workflow distribué multi-services devient nécessaire; Outbox pour fiabiliser la publication Kafka.
- Notification : Strategy par canal (email/SMS/push), Retry et Dead Letter Topic.
- Doctor : Builder pour des agrégats de profil plus riches; ne pas ajouter si le constructeur actuel suffit.
- Résilience Feign : Timeouts et Circuit Breaker/Resilience4j après définition des politiques de disponibilité.

Un pattern n'est utile que s'il résout un problème concret; éviter les abstractions décoratives.
