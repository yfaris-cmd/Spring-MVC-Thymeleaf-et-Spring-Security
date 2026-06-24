# ============================================================
# TP03 — Spring MVC, Thymeleaf & Spring Security
# ============================================================

**Module :** Architecture JEE et Systèmes Distribués  
**Vidéo :** [Spring MVC + Thymeleaf + Security](https://www.youtube.com/watch?v=FHy7raIldgg)

---

## Objectif

Application Web JEE de gestion de produits avec **Spring Boot**, **Spring Data JPA**, **Hibernate**, **Thymeleaf** et **Spring Security**.

---

## Prérequis

| Outil | Version |
|-------|---------|
| Java | 17+ |
| Maven | 3.x |
| Navigateur | Chrome / Firefox |
| MySQL | 8.x (optionnel, profil `mysql`) |

---

## Structure du projet

```
tp03/
├── pom.xml
├── src/main/java/ma/enset/tp03/
│   ├── Tp03Application.java
│   ├── config/DataInitializer.java
│   ├── product/
│   │   ├── entities/Product.java
│   │   ├── repositories/ProductRepository.java
│   │   └── web/ProductController.java
│   ├── security/SecurityConfig.java
│   └── web/LoginController.java
├── src/main/resources/
│   ├── application.properties
│   ├── application-mysql.properties
│   ├── static/css/app.css
│   └── templates/
│       ├── layout/main.html
│       ├── products/index.html, form.html, detail.html
│       ├── login.html
│       └── access-denied.html
└── src/test/java/ma/enset/tp03/product/
    └── ProductRepositoryTest.java
```

---

## Dépendances Maven

- Spring Web
- Spring Data JPA
- H2 & MySQL
- Thymeleaf (+ extras Spring Security)
- Lombok
- Spring Security
- Spring Validation

---

## Lancement

```bash
cd tp03
mvn spring-boot:run
```

Application : [http://localhost:8080](http://localhost:8080)

### Comptes de démonstration

| Utilisateur | Mot de passe | Rôles |
|-------------|--------------|-------|
| admin | admin | ADMIN, USER |
| user | user | USER |

### MySQL

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

Adapter `application-mysql.properties` (URL, utilisateur, mot de passe).

---

## Étapes du TP

### 1. Projet Spring Boot

Projet Maven avec `spring-boot-starter-parent` 3.3.5 et les dépendances listées ci-dessus.

### 2. Entité JPA `Product`

Entité avec validations Bean Validation (`@NotBlank`, `@Positive`, `@Min`, `@Size`).

### 3. Interface `ProductRepository`

Repository Spring Data JPA avec méthodes de recherche dérivées et requêtes `@Query`.

### 4. Test de la couche DAO

```bash
mvn test
```

Classe : `ProductRepositoryTest` — CRUD, recherche, stock faible.

### 5. Désactiver Spring Security (temporaire)

Dans `application.properties` :

```properties
tp03.security.enabled=false
```

Toutes les URLs deviennent accessibles sans authentification (étape de développement MVC).

### 6. Contrôleur MVC & vues Thymeleaf

| URL | Action |
|-----|--------|
| `GET /products` | Liste + recherche |
| `GET /products/new` | Formulaire d'ajout |
| `POST /products` | Création avec validation |
| `GET /products/{id}` | Détail d'un produit |
| `GET /products/{id}/edit` | Formulaire d'édition |
| `POST /products/{id}` | Mise à jour |
| `POST /products/{id}/delete` | Suppression |

Layout Thymeleaf (`layout/main.html`) + Bootstrap 5.

### 7. Sécuriser l'application

Remettre :

```properties
tp03.security.enabled=true
```

- Authentification par formulaire (`/login`)
- Accès `/products/**` réservé aux utilisateurs authentifiés
- Console H2 réservée au rôle `ADMIN`

### 8. Fonctionnalités supplémentaires

- **Recherche** par nom ou prix
- **Édition / mise à jour** d'un produit
- **Page détail** d'un produit
- **Alerte stock faible** (quantité &lt; 10)
- **Messages flash** après chaque action
- **Données de démo** au démarrage (`DataInitializer`)

---

## Console H2

[http://localhost:8080/h2-console](http://localhost:8080/h2-console)

- JDBC URL : `jdbc:h2:mem:tp03db`
- User : `sa` / Password : *(vide)*

*(Connexion réservée au compte `admin` lorsque la sécurité est activée.)*

---
