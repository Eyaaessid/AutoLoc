# Notes API AutoLoc

## A. Endpoints

| Contrôleur | Verbe et route | Service appelé | Succès | Erreurs |
|---|---|---|---:|---|
| AgenceController | POST `/api/agences` | `agenceService.create` | 201 | 400 |
| AgenceController | GET `/api/agences` | `agenceService.findAll` | 200 | — |
| AgenceController | GET `/api/agences/{id}` | `agenceService.findById` | 200 | 404 |
| AgenceController | PUT `/api/agences/{id}` | `agenceService.update` | 200 | 400, 404 |
| AgenceController | DELETE `/api/agences/{id}` | `agenceService.deleteById` | 204 | 404 |
| ClientController | POST `/api/clients` | `clientService.create` | 201 | 400 |
| ClientController | GET `/api/clients` | `clientService.findAll` | 200 | — |
| ClientController | GET `/api/clients/{id}` | `clientService.findById` | 200 | 404 |
| ClientController | PUT `/api/clients/{id}` | `clientService.update` | 200 | 400, 404 |
| ClientController | DELETE `/api/clients/{id}` | `clientService.deleteById` | 204 | 404 |
| ContratController | POST `/api/contrats` | `contratService.create` | 201 | 400 |
| ContratController | GET `/api/contrats` | `contratService.findAll` | 200 | — |
| ContratController | GET `/api/contrats/{id}` | `contratService.findById` | 200 | 404 |
| ContratController | PUT `/api/contrats/{id}` | `contratService.update` | 200 | 400, 404 |
| ContratController | DELETE `/api/contrats/{id}` | `contratService.deleteById` | 204 | 404 |
| EmployeController | POST `/api/employes` | `employeService.create` | 201 | 400 |
| EmployeController | GET `/api/employes` | `employeService.findAll` | 200 | — |
| EmployeController | GET `/api/employes/{id}` | `employeService.findById` | 200 | 404 |
| EmployeController | PUT `/api/employes/{id}` | `employeService.update` | 200 | 400, 404 |
| EmployeController | DELETE `/api/employes/{id}` | `employeService.deleteById` | 204 | 404 |
| EquipementController | POST `/api/equipements` | `equipementService.create` | 201 | 400 |
| EquipementController | GET `/api/equipements` | `equipementService.findAll` | 200 | — |
| EquipementController | GET `/api/equipements/{id}` | `equipementService.findById` | 200 | 404 |
| EquipementController | PUT `/api/equipements/{id}` | `equipementService.update` | 200 | 400, 404 |
| EquipementController | DELETE `/api/equipements/{id}` | `equipementService.deleteById` | 204 | 404 |
| MaintenanceController | POST `/api/maintenances` | `maintenanceService.create` | 201 | 400 |
| MaintenanceController | GET `/api/maintenances` | `maintenanceService.findAll` | 200 | — |
| MaintenanceController | GET `/api/maintenances/{id}` | `maintenanceService.findById` | 200 | 404 |
| MaintenanceController | PUT `/api/maintenances/{id}` | `maintenanceService.update` | 200 | 400, 404 |
| MaintenanceController | DELETE `/api/maintenances/{id}` | `maintenanceService.deleteById` | 204 | 404 |
| PaiementController | GET `/api/paiements` | `paiementService.findAll` | 200 | — |
| PaiementController | GET `/api/paiements/{id}` | `paiementService.findById` | 200 | 404 |
| ReservationController | POST `/api/reservations` | `reservationService.create` | 201 | 400 |
| ReservationController | GET `/api/reservations` | `reservationService.findAll` | 200 | — |
| ReservationController | GET `/api/reservations/{id}` | `reservationService.findById` | 200 | 404 |
| ReservationController | PUT `/api/reservations/{id}` | `reservationService.update` | 200 | 400, 404 |
| ReservationController | DELETE `/api/reservations/{id}` | `reservationService.deleteById` | 204 | 404 |
| VehiculeController | POST `/api/vehicules` | `vehiculeService.create` | 201 | 400 |
| VehiculeController | GET `/api/vehicules` | `vehiculeService.findAll` | 200 | — |
| VehiculeController | GET `/api/vehicules/{id}` | `vehiculeService.findById` | 200 | 404 |
| VehiculeController | PUT `/api/vehicules/{id}` | `vehiculeService.update` | 200 | 400, 404 |
| VehiculeController | DELETE `/api/vehicules/{id}` | `vehiculeService.deleteById` | 204 | 404 |

## B. Annotations Jackson

| Association | Annotation choisie | Justification |
|---|---|---|
| `Contrat.paiements` | `@JsonManagedReference("contrat-paiements")` | Expose la collection des paiements lors de la sérialisation d'un contrat. |
| `Paiement.contrat` | `@JsonBackReference("contrat-paiements")` | Coupe le retour vers le contrat et empêche la récursion. |
| `Agence.employes`, `Agence.vehicules` | `@JsonIgnore` | Ce sont les côtés inverses `mappedBy`; ils ne sont pas répétés dans les réponses d'agence. |
| `Client.reservations` | `@JsonIgnore` | Côté inverse `mappedBy`, ignoré pour éviter le cycle Client-Réservation. |
| `Equipement.vehicules` | `@JsonIgnore` | Côté inverse de la relation plusieurs-à-plusieurs. |
| `Reservation.contrat` | `@JsonIgnore` | Côté inverse `mappedBy` de la relation avec Contrat. |
| `Vehicule.reservations`, `Vehicule.maintenances` | `@JsonIgnore` | Collections inverses `mappedBy`, ignorées pour éviter les cycles de graphe. |

`@JsonBackReference` est le côté enfant d'une paire managed/back: Jackson ne sérialise pas cette propriété et l'utilise pour reconstituer la relation lors d'une désérialisation. `@JsonIgnore` exclut simplement une propriété de la sérialisation et de la désérialisation; il ne définit pas de paire parent-enfant. `Reservation.client` ne porte pas `@JsonBackReference`.

La propriété `spring.jackson.serialization.fail-on-empty-beans=false` évite une erreur Jackson si un proxy Hibernate LAZY sans propriété sérialisable est rencontré.

## C. Postman et Swagger

TODO: to fill by the student with a real example

Swagger UI : `/api/swagger-ui.html`.

## D. Anomalies SonarQube

TODO: to fill by the student

## E. Questions

1. **Quel est le rôle de `DispatcherServlet` et `HandlerMapping` ?** `DispatcherServlet` reçoit les requêtes HTTP et orchestre leur traitement. `HandlerMapping` associe chaque requête à la méthode de contrôleur correspondante.
2. **Pourquoi les contrôleurs dépendent-ils de `I...Service` ?** L'interface découple le contrôleur de l'implémentation, facilite les tests et laisse la logique métier dans la couche service.
3. **Pourquoi POST répond 201, DELETE 204 et une ressource absente 404 plutôt que 500 ?** 201 indique qu'une ressource a été créée; 204 confirme la suppression sans corps de réponse; 404 exprime une absence attendue côté client, tandis que 500 désigne une défaillance serveur imprévue.
4. **Pourquoi `PaiementController` est-il en lecture seule et pourquoi POST renvoie 405 ?** Le service de paiement ne fournit que la lecture, conformément au périmètre de l'atelier. Aucune méthode POST n'est mappée, donc Spring répond 405 Method Not Allowed pour cette route.
5. **Quels sont les risques d'exposer directement les entités JPA, et pourquoi ces annotations diffèrent-elles ?** Cela peut exposer des champs internes, déclencher des chargements LAZY, produire des graphes trop volumineux ou des récursions. `Contrat.paiements` utilise une paire managed/back pour inclure les paiements sans retour récursif; `Agence.vehicules` est ignoré car c'est une collection inverse que l'API ne souhaite pas développer dans la réponse.
