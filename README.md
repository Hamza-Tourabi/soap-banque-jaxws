# Web service bancaire SOAP (JAX-WS)

Activité pratique : création, déploiement, test et consommation d'un web service SOAP avec JAX-WS (Jakarta XML Web Services 4.x).

## Fonctionnalités
- Conversion d'un montant en euros vers dirhams (DH)
- Consultation d'un compte
- Consultation de la liste des comptes

## Architecture
```
Client Java (proxy SOAP) ─┐
SoapUI / Navigateur (WSDL)├── SOAP/HTTP ──> Serveur JAX-WS (BanqueService + JAXB)
Client .NET / PHP (à venir)┘
```

## Structure du repo
```
soap-banque-jaxws/
├── banque-ws-server/        # Service + serveur JAX-WS
├── banque-ws-client-java/   # Client SOAP Java (proxy généré par wsimport)
├── .gitignore
└── README.md
```

## Prérequis
- Java 17+
- Maven 3.8+
- SoapUI (pour les tests)

## 1. Lancer le serveur
```bash
cd banque-ws-server
mvn compile exec:java
```
Le service est publié sur `http://localhost:8082/BanqueWS`.

## 2. Consulter le WSDL
Ouvrir dans un navigateur : <http://localhost:8082/BanqueWS?wsdl>

| Élément | Rôle |
|---|---|
| `types` | Schéma XSD généré par JAXB (`Compte`, requêtes/réponses) |
| `message` | Messages d'entrée/sortie de chaque opération |
| `portType` | Opérations : `conversion`, `getCompte`, `getComptes` |
| `binding` | SOAP over HTTP |
| `service` | Nom du service et adresse du endpoint |

## 3. Tester avec SoapUI
1. *File → New SOAP Project*
2. *Initial WSDL* : `http://localhost:8082/BanqueWS?wsdl`
3. Lancer les requêtes générées (ex. `conversion` avec `montant = 100`)

## 4. Lancer le client Java
Le serveur doit tourner pendant la génération du proxy (`wsimport` lit le WSDL en ligne).
```bash
cd banque-ws-client-java
mvn generate-sources compile exec:java
```
Résultat attendu :
```
100 EUR = 1080.0 DH
Compte 1 : solde = ...
Liste des comptes : ...
```

## Dépannage
- `ClassNotFoundException: javax...` : mélange `javax.*` et `jakarta.*`. Avec JAX-WS 4.x, tout est en `jakarta.*`.
- Échec de `wsimport` : vérifier que le serveur tourne et que l'URL du WSDL répond.
- Port 8082 occupé : modifier l'URL dans `ServerJWS.java` et dans le `pom.xml` du client.

## Avancement
- [x] Service + serveur JAX-WS
- [x] Analyse du WSDL
- [x] Tests SoapUI
- [x] Client Java
- [ ] Client .NET
- [ ] Client PHP
- [ ] Déploiement dans un projet Spring Boot
