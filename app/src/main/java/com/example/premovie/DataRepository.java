package com.example.premovie;

import java.util.ArrayList;
import java.util.List;

public class DataRepository {
    private static List<Movie> movieList;

    public static List<Movie> getMovies() {
        if (movieList == null) {
            movieList = new ArrayList<>();
            movieList.add(new Movie("Skyfall", "James Bond's loyalty to M is tested when her past comes back to haunt her.", 7.8, R.drawable.skyfall, R.raw.skyfallst, "2012", "Skyfall - Adele"));
            movieList.add(new Movie("Spectre", "A cryptic message from Bond's past sends him on a trail to uncover a sinister organization.", 6.8, R.drawable.spectre, R.raw.spectrest, "2015", "Writings on the wall - Sam smiths"));
            movieList.add(new Movie("Fast Five", "Dominic Toretto and his crew of street racers plan a massive heist to buy their freedom.", 7.3, R.drawable.fastfive, R.raw.fastfivest, "2011", "Danza Kuduro - Omar"));
            movieList.add(new Movie("Furious 7", "Deckard Shaw seeks revenge against Dominic Toretto and his family for his comatose brother.", 7.1, R.drawable.fastseven, R.raw.furioussevenst, "2015", "See you again - Charlie Puth"));
            movieList.add(new Movie("No Time to Die", "James Bond has left active service. His peace is short-lived when Felix Leiter turns up asking for help.", 7.3, R.drawable.notimetodie, R.raw.notimetodiest, "2021", "No time to die - Billie Elish"));
            movieList.add(new Movie("Suicide Squad", "A secret government agency recruits some of the most dangerous incarcerated supervillains.", 5.9, R.drawable.suicidesquad, R.raw.suicidesquadst, "2016", "Heathens - Twenty One Pilots"));
        }
        return movieList;
    }

    public static List<Movie> getFavoriteMovies() {
        List<Movie> favorites = new ArrayList<>();
        for (Movie movie : getMovies()) {
            if (movie.isFavorite()) {
                favorites.add(movie);
            }
        }
        return favorites;
    }
}
