package com.egne.moviesapi.config;

import com.egne.moviesapi.entity.*;
import com.egne.moviesapi.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(
        GenreRepository genreRepository,
        MovieRepository movieRepository,
        ActorRepository actorRepository
    ) {
        return args -> {

            // ==============================
            // KAITSE: kui andmed juba olemas
            // ==============================
            if (movieRepository.count() > 0) {      
                return;
            }

            // ==============================
            //  Žanrid
            // ==============================
            Genre action = genreRepository.save(new Genre("Action"));
            Genre drama = genreRepository.save(new Genre("Drama"));
            Genre scifi = genreRepository.save(new Genre("Sci-Fi"));
            Genre comedy = genreRepository.save(new Genre("Comedy"));
            Genre thriller = genreRepository.save(new Genre("Thriller"));
            Genre romance = genreRepository.save(new Genre("Romance"));


            // ==============================
            //  Näitlejad
            // ==============================
            Actor keanu = actorRepository.save(new Actor("Keanu Reeves", LocalDate.of(1964, 9, 2)));
            Actor carrie = actorRepository.save(new Actor("Carrie-Anne Moss", LocalDate.of(1967, 8, 21)));
            Actor laurence = actorRepository.save(new Actor("Laurence Fishburne", LocalDate.of(1961, 7, 30)));
            Actor ellen = actorRepository.save(new Actor("Ellen Page", LocalDate.of(1987, 2, 21)));
            Actor leonardo = actorRepository.save(new Actor("Leonardo DiCaprio", LocalDate.of(1974, 11, 11)));
            Actor tom = actorRepository.save(new Actor("Tom Hanks", LocalDate.of(1956, 7, 9)));
            Actor meryl = actorRepository.save(new Actor("Meryl Streep", LocalDate.of(1949, 6, 22)));
            Actor brad = actorRepository.save(new Actor("Brad Pitt", LocalDate.of(1963, 12, 18)));
            Actor angelina = actorRepository.save(new Actor("Angelina Jolie", LocalDate.of(1975, 6, 4)));
            Actor robert = actorRepository.save(new Actor("Robert Downey Jr.", LocalDate.of(1965, 4, 4)));
            Actor chris = actorRepository.save(new Actor("Chris Hemsworth", LocalDate.of(1983, 8, 11)));
            Actor scarlett = actorRepository.save(new Actor("Scarlett Johansson", LocalDate.of(1984, 11, 22)));
            Actor tomh = actorRepository.save(new Actor("Tom Hardy", LocalDate.of(1977, 9, 15)));
            Actor ellenB = actorRepository.save(new Actor("Ellen Barkin", LocalDate.of(1954, 4, 16)));
            Actor samuel = actorRepository.save(new Actor("Samuel L. Jackson", LocalDate.of(1948, 12, 21)));

            
            // ==============================
            //  Filmid
            // ==============================
            // 1. The Matrix
Movie matrix = new Movie();
matrix.setTitle("The Matrix");
matrix.setReleaseYear(1999);
matrix.setDuration(136);
matrix.getGenres().add(action);
matrix.getGenres().add(scifi);
matrix.getActors().add(keanu);
matrix.getActors().add(carrie);
matrix.getActors().add(laurence);
movieRepository.save(matrix);

// 2. John Wick
Movie johnWick = new Movie();
johnWick.setTitle("John Wick");
johnWick.setReleaseYear(2014);
johnWick.setDuration(101);
johnWick.getGenres().add(action);
johnWick.getActors().add(keanu);
movieRepository.save(johnWick);

// 3. Inception
Movie inception = new Movie();
inception.setTitle("Inception");
inception.setReleaseYear(2010);
inception.setDuration(148);
inception.getGenres().add(scifi);
inception.getGenres().add(thriller);
inception.getActors().add(leonardo);
movieRepository.save(inception);

// 4. Titanic
Movie titanic = new Movie();
titanic.setTitle("Titanic");
titanic.setReleaseYear(1997);
titanic.setDuration(195);
titanic.getGenres().add(drama);
titanic.getActors().add(leonardo);
movieRepository.save(titanic);

// 5. Forrest Gump
Movie forrestGump = new Movie();
forrestGump.setTitle("Forrest Gump");
forrestGump.setReleaseYear(1994);
forrestGump.setDuration(142);
forrestGump.getGenres().add(drama);
forrestGump.getActors().add(tom);
movieRepository.save(forrestGump);

// 6. Iron Man
Movie ironMan = new Movie();
ironMan.setTitle("Iron Man");
ironMan.setReleaseYear(2008);
ironMan.setDuration(126);
ironMan.getGenres().add(action);
ironMan.getActors().add(robert);
movieRepository.save(ironMan);

// 7. Avengers
Movie avengers = new Movie();
avengers.setTitle("The Avengers");
avengers.setReleaseYear(2012);
avengers.setDuration(143);
avengers.getGenres().add(action);
avengers.getActors().add(robert);
avengers.getActors().add(chris);
avengers.getActors().add(ellen);
avengers.getActors().add(samuel);
movieRepository.save(avengers);

// 8. Captain America
Movie captainAmerica = new Movie();
captainAmerica.setTitle("Captain America: The First Avenger");
captainAmerica.setReleaseYear(2011);
captainAmerica.setDuration(124);
captainAmerica.getGenres().add(action);
captainAmerica.getActors().add(chris);
movieRepository.save(captainAmerica);

// 9. Black Widow
Movie blackWidow = new Movie();
blackWidow.setTitle("Black Widow");
blackWidow.setReleaseYear(2021);
blackWidow.setDuration(134);
blackWidow.getGenres().add(action);
blackWidow.getActors().add(scarlett);
movieRepository.save(blackWidow);

// 10. Spider-Man
Movie spiderman = new Movie();
spiderman.setTitle("Spider-Man: Homecoming");
spiderman.setReleaseYear(2017);
spiderman.setDuration(133);
spiderman.getGenres().add(action);
spiderman.getActors().add(tomh);
movieRepository.save(spiderman);

// 11. Pulp Fiction
Movie pulpFiction = new Movie();
pulpFiction.setTitle("Pulp Fiction");
pulpFiction.setReleaseYear(1994);
pulpFiction.setDuration(154);
pulpFiction.getGenres().add(drama);
pulpFiction.getActors().add(brad);
pulpFiction.getActors().add(samuel);
movieRepository.save(pulpFiction);

// 12. Fight Club
Movie fightClub = new Movie();
fightClub.setTitle("Fight Club");
fightClub.setReleaseYear(1999);
fightClub.setDuration(139);
fightClub.getGenres().add(comedy);
fightClub.getActors().add(brad);
movieRepository.save(fightClub);

// 13. Mr & Mrs Smith
Movie mrMrsSmith = new Movie();
mrMrsSmith.setTitle("Mr. & Mrs. Smith");
mrMrsSmith.setReleaseYear(2005);
mrMrsSmith.setDuration(120);
mrMrsSmith.getGenres().add(action);
mrMrsSmith.getActors().add(brad);
mrMrsSmith.getActors().add(angelina);
movieRepository.save(mrMrsSmith);

// 14. The Post
Movie thePost = new Movie();
thePost.setTitle("The Post");
thePost.setReleaseYear(2017);
thePost.setDuration(116);
thePost.getGenres().add(drama);
thePost.getActors().add(meryl);
thePost.getActors().add(tom);
movieRepository.save(thePost);

// 15. Million Dollar Baby
Movie millionDollarBaby = new Movie();
millionDollarBaby.setTitle("Million Dollar Baby");
millionDollarBaby.setReleaseYear(2004);
millionDollarBaby.setDuration(132);
millionDollarBaby.getGenres().add(romance);
millionDollarBaby.getActors().add(meryl);
movieRepository.save(millionDollarBaby);

// 16. Interstellar
Movie interstellar = new Movie();
interstellar.setTitle("Interstellar");
interstellar.setReleaseYear(2014);
interstellar.setDuration(169);
interstellar.getGenres().add(scifi);
interstellar.getActors().add(ellenB);
movieRepository.save(interstellar);

// 17. Django Unchained
Movie django = new Movie();
django.setTitle("Django Unchained");
django.setReleaseYear(2012);
django.setDuration(165);
django.getGenres().add(drama);
django.getActors().add(leonardo);
django.getActors().add(samuel);
movieRepository.save(django);

// 18. Lucy
Movie lucy = new Movie();
lucy.setTitle("Lucy");
lucy.setReleaseYear(2014);
lucy.setDuration(89);
lucy.getGenres().add(scifi);
lucy.getActors().add(scarlett);
movieRepository.save(lucy);

// 19. World War Z
Movie wwz = new Movie();
wwz.setTitle("World War Z");
wwz.setReleaseYear(2013);
wwz.setDuration(116);
wwz.getGenres().add(action);
wwz.getActors().add(brad);
movieRepository.save(wwz);

// 20. Eternals
Movie eternals = new Movie();
eternals.setTitle("Eternals");
eternals.setReleaseYear(2021);
eternals.setDuration(157);
eternals.getGenres().add(action);
eternals.getActors().add(angelina);
movieRepository.save(eternals);


            System.out.println("Sample data initialized");
        };
    }
}
