//Proyecto Creado en conjunto por: Juan Jose Tamayo Ospina (000193632) y Maria lucia Cadavid Martinez (000510397)
//Archivo desarrollado por Maria lucia Cadavid Martinez (000510397)
//openjdk-22

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;

//Creacion del ADTMovie para representar una pelicula segun los datos en el csv, e implementa Comparable para poder posteriormente integrar el metodo compareTo.

public class ADTMovie implements Comparable<ADTMovie> {

    long worldwide_gross,profit;
    int id, year, production_budget,domestic_gross, foreign_gross, month, vote_count, Action, Adeventure,  animation,  comedy,  crime,  documentary,  drama,  family,  fantasy,  history, horror, music, mystery, romance, science_fiction,  tv_movie,  thriller,  war,  western;
    String title;
    String match_key;
    String release_date;
    String original_language;
    String genre_list;
    String genres;
    double profit_margin, roi, pct_foreign;
    float popularity, vote_averange;

    public ADTMovie(int id, String title, int year, int production_budget, int domestic_gross, int foreign_gross, long worldwide_gross,
                    int month, long profit, double profit_margin, double roi, double pct_foreign, String match_key, float popularity,
                    String release_date, String original_language, float vote_averange, int vote_count, String genre_list, String genres,
                    int Action, int Adeventure, int animation, int comedy, int crime, int documentary, int drama, int family, int fantasy, int history, int horror, int music,
                    int mystery, int romance, int science_fiction, int tv_movie, int thriller, int war, int western) {

        this.id = id;
        this.title = title;
        this.year = year;
        this.production_budget = production_budget;
        this.domestic_gross = domestic_gross;
        this.foreign_gross = foreign_gross;
        this.worldwide_gross = worldwide_gross;
        this.month = month;
        this.profit = profit;
        this.profit_margin = profit_margin;
        this.roi = roi;
        this.pct_foreign = pct_foreign;
        this.match_key = match_key;
        this.popularity = popularity;
        this.release_date = release_date;
        this.original_language = original_language;
        this.vote_averange = vote_averange;
        this.vote_count = vote_count;
        this.genre_list = genre_list;
        this.genres = genres;
        this.Action = Action;
        this.Adeventure = Adeventure;
        this.animation = animation;
        this.comedy = comedy;
        this.crime = crime;
        this.documentary = documentary;
        this.drama = drama;
        this.family = family;
        this.fantasy = fantasy;
        this.history = history;
        this.horror = horror;
        this.music = music;
        this.mystery = mystery;
        this.romance = romance;
        this.science_fiction = science_fiction;
        this.tv_movie = tv_movie;
        this.thriller = thriller;
        this.war = war;
        this.western = western;

    }

    //Integracion del metodo compareTo segun el ano, y en caso de ser iguales por el mes

    @Override public int compareTo(ADTMovie other)
    {

        if (this.year != other.year) {
            return Integer.compare(this.year, other.year);
        } else {
            return Integer.compare(this.month, other.month);
        }

    }

    //Metodo usado para eliminar datos repetidos de la lista

    @Override public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ADTMovie pelicula = (ADTMovie) obj;
        return year == pelicula.year && title.equals(pelicula.title);
    }

    //Metodo usado para eliminar datos repetidos de la lista

    @Override
    public int hashCode() {
        return Objects.hash(title, year);
    }

    //Metodos relacionados con ordenar los datos

    //Metodo para ordenar el ArrayList segun un comparator de forma ascendiente o descendiente

    public static ArrayList<ADTMovie> SortByDesAscWay(ArrayList<ADTMovie> movies, int m, Comparator<ADTMovie> comparator, boolean Way){

        ArrayList<ADTMovie> sortmovies = removeDuplicates(movies);

        if(Way){
            sortmovies.sort(comparator.reversed());
        }else {
            sortmovies.sort(comparator);
        }

        ArrayList<ADTMovie> temp = new ArrayList<>();

        if (movies.size() < m){
            temp.addAll(sortmovies);
        }else {
            for (int i = 0; i < m; i++) {
                temp.add(sortmovies.get(i));
            }
        }

        return temp;

    }

    //Obtener una pelicula a partir de un ano y un mes

    public static ArrayList<ADTMovie> getMovieByMonthYear(ArrayList<ADTMovie> movies, int year, int month) {

        ArrayList<ADTMovie> temp = new ArrayList<>();
        for(ADTMovie movie : movies) {
            if (movie.year == year && movie.month == month) {
                temp.add(movie);
            }
        }

        return temp;

    }

    //Remueve varios datos duplicados que pueden generar problemas

    public static ArrayList<ADTMovie> removeDuplicates(ArrayList<ADTMovie> movies) {

        ArrayList<ADTMovie> temp = new ArrayList<>();
        for (ADTMovie movie : movies) {
            if (!temp.contains(movie)) {temp.add(movie);}
        }

        return temp;

    }

}
