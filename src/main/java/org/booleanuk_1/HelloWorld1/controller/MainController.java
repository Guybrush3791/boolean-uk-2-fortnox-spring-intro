package org.booleanuk_1.HelloWorld1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Random;

@RestController
public class MainController {

    private static final List<String> jokes = List.of(
            "Why did the Spring Boot developer refuse to play cards? Because they were afraid of getting a NullPointerException from a bad 'deck'laration!",
            "How does a Spring Boot app apologize? It sends a @RestControllerAdvice with a sincere 'I'm bean' sorry!",
            "Why was the @Autowired bean always invited to parties? Because it knew how to inject some fun into any dependency!",
            "What's a Spring Boot developer's favorite exercise? Running the application with --spring.profiles.active=prod to build those production muscles!",
            "Why did the advanced Spring Boot dev break up with JPA? It had too many unresolved entity relationships and couldn't commit!",
            "How do Spring Boot developers handle breakups? They use @Transactional(rollbackFor = HeartbreakException.class) to revert all changes!",
            "Why don't Spring Boot controllers ever get lost in the code? They always follow the @RequestMapping path to enlightenment!",
            "What's the difference between a Spring Boot app and a magician? The app can make beans appear out of nowhere with @ComponentScan!",
            "Why was the Spring Boot service layer so confident? It had impeccable @Service with a side of retryable resilience!",
            "How does a Spring Boot developer propose marriage? With a @Configuration class that binds their properties forever!"
    );
    private static final Random rnd = new Random();

    @GetMapping("/joke")
    public String getRandomJoke() {

        int rndIndex = rnd.nextInt(jokes.size());

        return jokes.get(rndIndex);
    }

    @GetMapping("/joke/count")
    public Integer getJokeCount() {

        return jokes.size();
    }

    @GetMapping("/joke/count/{index}")
    public String getJokeByIndex(@PathVariable int index) {

        if (index < 0 || index >= jokes.size())
            return null;

        return jokes.get(index);
    }
}