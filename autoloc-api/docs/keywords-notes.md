# Atelier Keyword — Spring Data JPA

| N° | Entité | Attributs concernés | Keyword(s) Spring Data | Méthode du repository | Endpoint |
|---:|---|---|---|---|---|
| 1 | Vehicule | `marque` | `findBy` | `findByMarque` | GET `/api/vehicules/marque/{marque}` |
| 2 | Vehicule | `categorie` | `findBy` | `findByCategorie` | GET `/api/vehicules/categorie/{categorie}` |
| 3 | Vehicule | `statut` = `DISPONIBLE` | `findBy` | `findByStatut` | GET `/api/vehicules/disponibles` |
| 4 | Agence | `ville` | `findBy` | `findByVille` | GET `/api/agences/ville/{ville}` |
| 5 | Vehicule | `marque` | `Containing`, `IgnoreCase` | `findByMarqueContainingIgnoreCase` | GET `/api/vehicules/search/marque?contient=` |
| 6 | Vehicule | `modele` | `StartingWith`, `IgnoreCase` | `findByModeleStartingWithIgnoreCase` | GET `/api/vehicules/search/modele?debut=` |
| 7 | Agence | `nom` | `EndingWith`, `IgnoreCase` | `findByNomEndingWithIgnoreCase` | GET `/api/agences/search/nom?fin=` |
| 8 | Vehicule | `tarifJournalier` (`BigDecimal`) | `GreaterThan` | `findByTarifJournalierGreaterThan` | GET `/api/vehicules/tarif/superieur/{valeur}` |
| 9 | Vehicule | `tarifJournalier` (`BigDecimal`) | `LessThan` | `findByTarifJournalierLessThan` | GET `/api/vehicules/tarif/inferieur/{valeur}` |
| 10 | Vehicule | `tarifJournalier` (`BigDecimal`) | `GreaterThanEqual` | `findByTarifJournalierGreaterThanEqual` | GET `/api/vehicules/tarif/minimum/{valeur}` |
| 11 | Vehicule | `marque`, `statut` = `DISPONIBLE` | `And` | `findByMarqueAndStatut` | GET `/api/vehicules/marque/{marque}/disponibles` |
| 12 | Vehicule | `categorie` in `SUV`, `BERLINE` | `In` | `findByCategorieIn` | GET `/api/vehicules/categories/suv-berline` |
| 13 | Vehicule | `marque`, `tarifJournalier` (`BigDecimal`) | `And`, `LessThan` | `findByMarqueAndTarifJournalierLessThan` | GET `/api/vehicules/marque/{marque}/tarif-inferieur/{valeur}` |
| 14 | Reservation | `dateDebut` (`LocalDate`) | `After` | `findByDateDebutAfter` | GET `/api/reservations/debut-apres?date=` |
| 15 | Reservation | `dateFin` (`LocalDate`) | `Before` | `findByDateFinBefore` | GET `/api/reservations/fin-avant?date=` |
| 16 | Maintenance | `dateFin` (`LocalDate`) | `Between` | `findByDateFinBetween` | GET `/api/maintenances/fin-entre?debut=&fin=` |
| 17 | Vehicule | `statut` = `DISPONIBLE`, tri par `tarifJournalier` | `OrderBy`, `Asc` | `findByStatutOrderByTarifJournalierAsc` | GET `/api/vehicules/disponibles/tri-tarif-croissant` |
| 18 | Vehicule | `tarifJournalier` | `OrderBy`, `Desc` | `findAllByOrderByTarifJournalierDesc` | GET `/api/vehicules/tri-tarif-decroissant` |

Les noms de propriétés suivent les entités: catégorie et statut sont des enums, le tarif est un `BigDecimal` nommé `tarifJournalier`, et les dates sont des `LocalDate`. Les deux filtres de réservation sont convertis en `ReservationResponseDto` dans des méthodes de service `@Transactional(readOnly = true)` pour accéder aux associations LAZY pendant le mapping.

Aucune requête `@Query`, JPQL ou SQL natif n'est utilisée: les recherches sont définies par les noms de méthodes Spring Data JPA.
