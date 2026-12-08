
import java.util.ArrayList;
import java.util.Collections;

class MovieWatchlist{

    static ArrayList<String> movies = new ArrayList<>();

    static void addMovie(String name) {
        if (!movies.contains(name)) {
            movies.add(name);
            System.out.println(name + " added to watchlist");
        } else {
            System.out.println(name + " already exists");
        }
    }

    static void removeMovie(String name) {
        if (movies.remove(name)) {
            System.out.println(name + " removed from watchlist");
        } else {
            System.out.println("Movie not found");
        }
    }

    static void searchMovie(String name) {
        if (movies.contains(name)) {
            System.out.println(name + " found in watchlist");
        } else {
            System.out.println(name + " not found");
        }
    }

    static void displayMovies() {
        System.out.println("\nMy Watchlist:");

        if (movies.isEmpty()) {
            System.out.println("Watchlist is empty");
        } else {
            for (String movie : movies) {
                System.out.println(movie);
            }
        }
    }

    static void displayAlphabetically() {
        ArrayList<String> sortedMovies = new ArrayList<>(movies);

        Collections.sort(sortedMovies);

        System.out.println("\nMovies in Alphabetical Order:");

        for (String movie : sortedMovies) {
            System.out.println(movie);
        }
    }

    public static void main(String[] args) {

        addMovie("Avatar");
        addMovie("Inception");
        addMovie("Titanic");
        addMovie("Interstellar");

        addMovie("Avatar");

        displayMovies();

        searchMovie("Titanic");
        searchMovie("KGF");

        removeMovie("Inception");

        displayMovies();

        displayAlphabetically();
    }
}
