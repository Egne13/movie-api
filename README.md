# Movies-api

🎬 Movie API
📖 Overview

Movie API is a RESTful backend application built with Spring Boot.
The project allows managing movies, actors and genres, including relationships
between them (many-to-many).
This API was created as a learning project to practice:
**REST principles
**Spring Boot & JPA
**SQLite database integration
**Entity realtionships

The application also includes sample data that is automatically loaded on startup.


# Technologies

This project is built using the following technologies:
| **Java 17+        | Main programming language.  
| **Spring Boot     | Framework for building the REST API and handling dependency injection.
| **Spring Data JPA | For object-relational mapping and database access.
| **SQLite          | Lightweight relation database for persisting- movies, actors, genres.
| **Hibernate       | JPA implementation for ORM.
| **Maven           | Dependency management and build tool.

These technologies allow easy setup, quick development and straightforward database management for the movie API.


# Database (SQLite)

The application uses SQLite to store data in a lightweight relational database. On first startup, the apliccation initializes sample data automatically using a CommandLineRunner.

**Database file        : movies.db (created in the project root)
**Sample data includes : 5+ genres
                         Command20 + movies
                         15+ actors
                         Relationships between movies, actors and genres

To reset data, stop the application, delete the "movies.db" file and restart.


# Project Structure

movie-api/
├─ README.md
├─ pom.xml
├─ movies.db              # SQLite database file
├─ src/
│  ├─ main/
│  │  ├─ java/com/egne/moviesapi/
│  │  │  ├─ controller/   # REST controllers for Movies, Actors, Genres
│  │  │  ├─ entity/       # JPA entities: Movie, Actor, Genre
│  │  │  ├─ repository/   # Spring Data repositories
│  │  │  ├─ service/      # Service layer with business logic
│  │  │  └─ config/       # DataInitializer and app configuration
│  │  └─ resources/
│  │     ├─ application.properties
│  │     └─ ...
│  └─ test/java/com/egne/moviesapi/
│     └─ MoviesApiApplicationTests.java


# Sample Data

The application automatically initializes sample data on startup. It includes:
| **Genres  |  Action, Sci-Fi, Drama, Thriller, Comedy
| **Actors  |  Keanu Reeves, Carrie-Anne Moss, Laurence Fishburne, Ellen Page, 
               Leonardo DiCaprio, Tom Hanks, Meryl Streep, Brad Pitt, Angelina Jolie,   Robert Downey Jr., Chris Hemsworth, Scarlett Johansson, Tom Hardy, Ellen Burstyn, Samuel L. Jackson
| **Movies  |  20+ films across genres, each linked with multiple actors and
               genres.

 The sample data ensures that endpoints return meaningful responses immediately, without needing manual creation.


 # API Endpoints

 Below are the main API endpoints with example usage:

 ******MOVIES******
 Method   |          Endpoint            |         Description 
 --------------------------------------------------------------------------------------------
 GET      | /api/movies                  | Get all movies (paginated)   
 GET      | /api/movies/{id}             | Get movie by ID
 POST     | /api/movies                  | Create a new movie (JSON body)              
 PUT      | /api/movies{id}              | Update movie details
 DELETE   | /api/movies/{id}             | Delete a movie by ID
 PUT      | /api/movies/{movieId}/genres | Add genre to movie
            /{genreId}
Example cURL:
curl -X GET http://localhost:8080/api/movies 
curl -X POST http://localhost:8080/api/movies -H 'Content-Type: application/json' -d '{"title":"Inception","releaseYear":2010,"duration":148}' 

******ACTORS******
Method    |          Endpoint            |         Description
---------------------------------------------------------------------------------------------
GET       | /api/actors                  | Get all actors
GET       | /api/actors/{id}             | Get actor by ID
GET       | /api/actors/{id}/movies      | Get all movies for an actor
POST      | /api/actors                  | Create a new actor
DELETE    | /api/actors/{id}             | Delete actor

Example cURL:
curl -X GET http://localhost:8080/api/actors/1/movies 

******GENRES******
Method    |          Endpoint            |         Description
---------------------------------------------------------------------------------------------GET       | /api/genres                  | Get all genres
GET       | /api/genres/{id}             | Get genre by ID
POST      | /api/genres                  | Greate new genre
DELET     | /api/genres/{id}             | Delere genre


# HOW TO RUN

1. Clone or download the repository
   git clone https://gitea.kood.tech/egnekrillo/movie-api.git
   cd movie-api

2. Build and run the application using Maven
   mvn clear install
   mvn spring-boot:run

3. The application will start on http://localhost:8080 and automatically initialize 
   sample data.

4. Use Postman or cURL to test the endpoints.


# Testing with Postman

**GET all movies      ||  GET http://localhost:8080/api/movies
**GET movie by ID     ||  GET http://localhost:8080/api/movies/1
**POST a new actor    || POST http://localhost:8080/api/actors with JSON body
**GET movies for actor||  GET http://localhost:8080/api/actors/1/movies

**! In Postman, set Content-Type: application/json for POST/PUT requests
    and include JSON body as required.



# Written by
Egne Krillo

2026


