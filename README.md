
# 🎬 Movie API
## 📖 Overview

Movie API is a RESTful backend application built with Spring Boot.
The project allows managing movies, actors and genres, including relationships
between them (many-to-many).
This API was created as a learning project to practice:
- REST principles
- Spring Boot & JPA
- SQLite database integration
- Entity relationships

The application also includes sample data that is automatically loaded on startup.


# Technologies

This project is built using the following technologies:

| Technology        | Description |
|-------------------|-------------|
| **Java 17+**      | Main programming language. |
| **Spring Boot**   | Framework for building the REST API and handling dependency injection. |
| **Spring Data JPA** | For object-relational mapping and database access. |
| **SQLite**        | Lightweight relational database for persisting movies, actors, and genres. |
| **Hibernate**     | JPA implementation for ORM. |
| **Maven**         | Dependency management and build tool. |

These technologies allow easy setup, quick development and straightforward database management for the movie API.


# Database (SQLite)

The application uses SQLite to store data in a lightweight relational database. On first startup, the application initializes sample data automatically using a CommandLineRunner.

- **Database file**: movies.db (created in the project root)
- **Sample data includes**:
  - 5+ genres
  - 20+ movies
  - 15+ actors
  - Relationships between movies, actors, and genres

To reset data, stop the application, delete the "movies.db" file and restart.


# Project Structure

```
movie-api/
├── README.md
├── HELP.md
├── pom.xml
├── mvnw
├── mvnw.cmd
├── movies.db                      # SQLite database file
├── src/
│   ├── main/
│   │   ├── java/com/egne/moviesapi/
│   │   │   ├── MovieApiApplication.java     # Main Spring Boot application
│   │   │   ├── config/
│   │   │   │   └── DataInitializer.java     # Initialize sample data
│   │   │   ├── controller/
│   │   │   │   ├── MovieController.java     # REST API for movies
│   │   │   │   ├── ActorController.java     # REST API for actors
│   │   │   │   └── GenreController.java     # REST API for genres
│   │   │   ├── entity/
│   │   │   │   ├── Movie.java               # Movie JPA entity
│   │   │   │   ├── Actor.java               # Actor JPA entity
│   │   │   │   └── Genre.java               # Genre JPA entity
│   │   │   ├── repository/
│   │   │   │   ├── MovieRepository.java     # Movie database queries
│   │   │   │   ├── ActorRepository.java     # Actor database queries
│   │   │   │   └── GenreRepository.java     # Genre database queries
│   │   │   ├── service/
│   │   │   │   ├── MovieService.java        # Movie business logic
│   │   │   │   ├── ActorService.java        # Actor business logic
│   │   │   │   └── GenreService.java        # Genre business logic
│   │   │   └── exception/
│   │   │       ├── GlobalExceptionHandler.java  # Global error handling
│   │   │       └── ResourceNotFoundException.java # Custom exception
│   │   └── resources/
│   │       ├── application.properties       # App configuration
│   │       ├── static/                      # Static files
│   │       └── templates/                   # HTML templates
│   └── test/
│       └── java/com/egne/moviesapi/
│           └── MoviesApiApplicationTests.java
└── target/                        # Build output (compiled classes, JAR)
```


# Sample Data

The application automatically initializes sample data on startup. It includes:

| Category | Details |
|----------|----------|
| **Genres** | Action, Sci-Fi, Drama, Thriller, Comedy |
| **Actors** | Keanu Reeves, Carrie-Anne Moss, Laurence Fishburne, Ellen Page, Leonardo DiCaprio, Tom Hanks, Meryl Streep, Brad Pitt, Angelina Jolie, Robert Downey Jr., Chris Hemsworth, Scarlett Johansson, Tom Hardy, Ellen Burstyn, Samuel L. Jackson |
| **Movies** | 20+ films across genres, each linked with multiple actors and genres. |

 The sample data ensures that endpoints return meaningful responses immediately, without needing manual creation.


# API Endpoints

Below are the main API endpoints with example usage:

## Movies

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/movies | Get all movies (paginated) |
| GET | /api/movies/{id} | Get movie by ID |
| POST | /api/movies | Create a new movie (JSON body) |
| PUT | /api/movies/{id} | Update movie details |
| DELETE | /api/movies/{id} | Delete a movie by ID |
| PUT | /api/movies/{movieId}/genres/{genreId} | Add genre to movie |
**Example cURL:**
```bash
curl -X GET http://localhost:8080/api/movies
curl -X POST http://localhost:8080/api/movies -H 'Content-Type: application/json' -d '{"title":"Inception","releaseYear":2010,"duration":148}'
```

## Actors

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/actors | Get all actors |
| GET | /api/actors/{id} | Get actor by ID |
| GET | /api/actors/{id}/movies | Get all movies for an actor |
| POST | /api/actors | Create a new actor |
| DELETE | /api/actors/{id} | Delete actor |

**Example cURL:**
```bash
curl -X GET http://localhost:8080/api/actors/1/movies
```

## Genres

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/genres | Get all genres |
| GET | /api/genres/{id} | Get genre by ID |
| POST | /api/genres | Create a new genre |
| DELETE | /api/genres/{id} | Delete genre | 
   ```

2. Build and run the application using Maven
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

3. The application will start on http://localhost:8080 and automatically initialize sample data.

4. Use Postman or cURL to test the endpoints.


# Testing with Postman

| Test Case | Endpoint |
|-----------|----------|
| GET all movies | GET http://localhost:8080/api/movies |
| GET movie by ID | GET http://localhost:8080/api/movies/1 |
| POST a new actor | POST http://localhost:8080/api/actors with JSON body |
| GET movies for actor | GET http://localhost:8080/api/actors/1/movies |

**Note:** In Postman, set Content-Type: application/json for POST/PUT requests and include JSON body as required.

**Delete behavior** 
DELETE endpoints permenently removes data from the database. The application uses a persistent SQLite database. Restarting the application does not restore deleted data.

## Postman Collection

You can import and run the API collection in Postman.

- Import from file:
  1. Download the collection file `movie-api.postman_collection.json.json` from this repository.
  2. In Postman click **Import → File** and select the downloaded file.

# Written by

Egne Krillo (2026)


