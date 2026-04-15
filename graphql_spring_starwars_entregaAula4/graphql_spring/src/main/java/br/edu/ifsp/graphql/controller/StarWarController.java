package br.edu.ifsp.graphql.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;

import br.edu.ifsp.graphql.model.Character;
import br.edu.ifsp.graphql.model.Droid;
import br.edu.ifsp.graphql.model.Episode;
import br.edu.ifsp.graphql.model.Human;
import br.edu.ifsp.graphql.model.Review;
import br.edu.ifsp.graphql.model.ReviewInput;
import br.edu.ifsp.graphql.model.Starship;

@Controller
public class StarWarController {

    private List<Human> humans = new ArrayList<>();
    private List<Droid> droids = new ArrayList<>();
    private List<Starship> starships = new ArrayList<>();

    @QueryMapping
    public List<Human> humans() {
        return humans;
    }

    @QueryMapping
    public List<Starship> starships() {
        return starships;
    }

    @QueryMapping
    public Character character(@Argument String id) {
        for (Human h : humans) {
            if (h.getId().equals(id))
                return h;
        }
        for (Droid d : droids) {
            if (d.getId().equals(id))
                return d;
        }
        return null;
    }

    @MutationMapping
    public Human createHuman(@Argument String id,
            @Argument String name,
            @Argument Double height) {

        Human human = new Human(id, name, new ArrayList<>(), new ArrayList<>(), height);
        humans.add(human);

        return human;
    }

    @MutationMapping
    public Droid createDroid(@Argument String id,
            @Argument String name,
            @Argument String primaryFunction) {

        Droid droid = new Droid(id, name, new ArrayList<>(), new ArrayList<>(), primaryFunction);
        droids.add(droid);

        return droid;
    }

    @MutationMapping
    public Starship createStarship(@Argument Integer id,
            @Argument String name,
            @Argument Double length) {

        Starship starship = new Starship(id, name, length);
        starships.add(starship);

        return starship;
    }

    @MutationMapping
    public Character addFriend(@Argument String characterId,
            @Argument String friendId) {

        Character character = character(characterId);
        Character friend = character(friendId);

        if (character != null && friend != null) {
            character.getFriends().add(friend);
        }

        return character;
    }

    /*
     * Mapeado no resources/graphql/scheme.graphqls
     * 
     * type Query {
     * hero(episode: Episode): Character
     * }
     */
    @QueryMapping
    public Character hero(@Argument Episode episode) {
        return new Human(
                "1001",
                "Luke Skaywalker",
                List.of(episode != null ? episode : Episode.NEWHOPE),
                List.of(),
                1.75);
    }

    /*
     * Mapeado no resources/graphql/scheme.graphqls
     * 
     * type Query {
     * droid(id: ID!): Droid
     * }
     */
    @QueryMapping
    public Droid droid(@Argument String id) {
        return new Droid(
                id,
                "R2-D2",
                List.of(Episode.NEWHOPE, Episode.EMPIRE, Episode.JEDI),
                List.of(),
                "Astromech");
    }

    /*
     * Mapeado no resources/graphql/scheme.graphqls
     * 
     * type Query {
     * search(text: String!): [SearchResult!]!
     * }
     */
    @QueryMapping
    public List<Object> search(@Argument String text) {
        return List.of(
                new Droid("2001", "R2-D2", List.of(), List.of(), "Astromech"),
                new Human("1001", "Luke Skywalker", List.of(), List.of(), 1.72f),
                new Starship(3000, "Millenium Falcon", 1000));
    }

    /*
     * Mapeado no resources/graphql/scheme.graphqls
     * 
     * type Mutation {
     * createReview(episode: Episode!, review: ReviewInput!): Review
     * }
     */
    @MutationMapping
    public Review createReview(@Argument Episode episode, @Argument ReviewInput review) {
        return new Review(review.getStars(), review.getCommentary());
    }

}
