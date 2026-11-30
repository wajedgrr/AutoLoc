# Tests des RestControllers AutoLoc

Base URL : `http://localhost:8085/api` (port 8085 + context-path /api)
Swagger UI : `http://localhost:8085/api/swagger-ui/index.html`

Pour chaque entité `{e}` ∈ agence, client, contrat, employe, equipement, maintenance, paiement, reservation, vehicule :

| Méthode | URL            | Body (JSON) |
|---------|----------------|-------------|
| GET     | /{e}           | -           |
| GET     | /{e}/{id}      | -           |
| POST    | /{e}           | objet sans id |
| PUT     | /{e}           | objet avec id |
| DELETE  | /{e}/{id}      | -           |

Exemples de body :
- agence : `{"nom":"AutoLoc Tunis","ville":"Tunis","adresse":"Av. Habib Bourguiba","telephone":"71000000"}`
- client : `{"nom":"Ben Ali","prenom":"Sami","email":"sami@mail.com","telephone":"22111222","numPermis":"P12345","dateInscription":"2026-01-15"}`
- equipement : `{"libelle":"GPS"}`
- employe : `{"nom":"Trabelsi","prenom":"Ines","role":"<valeur de RoleEmploye>"}`
- PUT : même body + l'identifiant (ex. `"idClient":1`)
