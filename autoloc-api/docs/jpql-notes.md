# Atelier JPQL

| N° | Besoin | Entité(s) | Requête JPQL | Méthode | Endpoint |
|---:|---|---|---|---|---|
| 1 | Lister les véhicules d'une agence | `Vehicule`, `Agence` | `SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence` | `getVehiculesByAgence(Long idAgence)` | GET `/api/vehicules/agence/{idAgence}` |
| 2 | Lister les réservations d'un client | `Reservation`, `Client` | `SELECT r FROM Reservation r WHERE r.client.idClient = :idClient` | `getReservationsByClient(Long idClient)` | GET `/api/reservations/jpql/client/{idClient}` |
| 3 | Compter les véhicules par agence, y compris les agences sans véhicule | `Agence`, `Vehicule` | `SELECT a.idAgence, a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence, a.nom` | `countVehiculesByAgence()` | GET `/api/agences/vehicules/count` |
| 4 | Compter les réservations par client, y compris les clients sans réservation | `Client`, `Reservation` | `SELECT c.idClient, c.nom, c.prenom, COUNT(r) FROM Client c LEFT JOIN c.reservations r GROUP BY c.idClient, c.nom, c.prenom` | `countReservationsByClient()` | GET `/api/clients/reservations/count` |

Les requêtes sont du JPQL et ciblent les noms des entités et de leurs attributs Java, pas les tables/colonnes SQL. Les paramètres nommés sont liés avec `@Param`. Les deux agrégations partent de l'entité parent en `LEFT JOIN` pour conserver les parents sans enfant; les colonnes non agrégées figurent toutes dans `GROUP BY`. Les résultats agrégés (`Object[]`) sont convertis en maps lisibles par les services. Le résultat de réservation est converti en `ReservationResponseDto` pendant une transaction en lecture seule.
