//Proyecto Creado en conjunto por: Juan Jose Tamayo Ospina (000193632) y Maria lucia Cadavid Martinez (000510397)
//Archivo desarrollado por Maria lucia Cadavid Martinez (000510397)
//openjdk-22

import com.opencsv.CSVReader;
import java.io.FileReader;
import java.util.ArrayList;

//Clase para poder leer el archivo csv y formar un ArrayList de ADTMOVIE con los datos recogidos. Con el parametro string, el cual hace referencia a la direccion del archivo.

public class ReadDataLineByLine{

    public ArrayList<ADTMovie> ReadDataLineByLine(String file)
    {

        ArrayList<ADTMovie> movie = new ArrayList<>();

        try {

            //Inicializar el lector de csv.

            FileReader filereader = new FileReader(file);
            CSVReader csvReader = new CSVReader(filereader);
            String[] nextRecord;
            csvReader.readNext();

            //Lee linea a linea en el archivo, recoge los datos y los guarda en un ADTMovie

            while ((nextRecord = csvReader.readNext()) != null) {

                //Inicializar las variables principales

                long worldwide_gross,profit;
                int id, year, production_budget,domestic_gross, foreign_gross, month, vote_count, Action, Adeventure,  animation,  comedy,  crime,  documentary,  drama,  family,  fantasy,  history, horror, music, mystery, romance, science_fiction,  tv_movie,  thriller,  war,  western;
                String title, match_key, release_date, original_language,  genre_list, genres;
                double profit_margin, roi, pct_foreign;
                float popularity, vote_averange;

                //Definicion de las variables

                id = parseInteger(nextRecord[0]);
                title = nextRecord[1];
                year = parseInteger(nextRecord[2]);
                production_budget = parseInteger(nextRecord[3]);
                domestic_gross = parseInteger(nextRecord[4]);
                foreign_gross = parseInteger(nextRecord[5]);
                worldwide_gross = parseLong((nextRecord[6]));
                month = parseInteger(nextRecord[7]);
                profit = parseLong(nextRecord[8]);
                profit_margin = parseDouble(nextRecord[9]);
                roi = parseDouble(nextRecord[10]);
                pct_foreign = parseDouble(nextRecord[11]);
                match_key = nextRecord[12];
                popularity = parseFloat(nextRecord[13]);
                release_date = nextRecord[14];
                original_language = nextRecord[15];
                vote_averange = parseFloat(nextRecord[16]);
                vote_count = parseInteger(nextRecord[17]);
                genre_list = nextRecord[18];
                genres = nextRecord[19];
                Action = parseInteger(nextRecord[20]);
                Adeventure = parseInteger(nextRecord[21]);
                animation = parseInteger(nextRecord[22]);
                comedy = parseInteger(nextRecord[23]);
                crime = parseInteger(nextRecord[24]);
                documentary = parseInteger(nextRecord[25]);
                drama = parseInteger(nextRecord[26]);
                family = parseInteger(nextRecord[27]);
                fantasy = parseInteger(nextRecord[28]);
                history = parseInteger(nextRecord[29]);
                horror = parseInteger(nextRecord[30]);
                music = parseInteger(nextRecord[31]);
                mystery = parseInteger(nextRecord[32]);
                romance = parseInteger(nextRecord[33]);
                science_fiction = parseInteger(nextRecord[34]);
                tv_movie = parseInteger(nextRecord[35]);
                thriller = parseInteger(nextRecord[36]);
                war = parseInteger(nextRecord[37]);
                western = parseInteger(nextRecord[38]);

                //Crea el ADTMovie y lo agrega al ArrayList

                ADTMovie s = new ADTMovie(id,title,year,production_budget,domestic_gross,foreign_gross,worldwide_gross,month,
                        profit,profit_margin,roi,pct_foreign,match_key,popularity,release_date,original_language,vote_averange,vote_count,
                        genre_list,genres,Action,Adeventure,animation,comedy,crime,documentary,drama,family,fantasy,
                        history,horror,music,mystery,romance,science_fiction,tv_movie,thriller,war,western);

                movie.add(s);

            }

            return movie;

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return movie;

    }

    //Funciones para evitar errores al definir las variables

    private int parseInteger(String value) {
        try {
            if (value.equals("-inf") || value.isEmpty()) {
                return 0;  // Devuelve 0 si es -inf o está vacío
            }
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return 0;   // Devuelve 0 si es -inf o está vacío
        }
    }

    private long parseLong(String value) {
        try {
            if (value.equals("-inf") || value.isEmpty()) {
                return 0;   // Devuelve 0 si es -inf o está vacío
            }
            return Long.parseLong(value);
        } catch (NumberFormatException e) {
            return 0;  // Devuelve 0 si es -inf o está vacío
        }
    }

    private double parseDouble(String value) {
        try {
            if (value.equals("-inf") || value.isEmpty()) {
                return 0;   // Devuelve 0 si es -inf o está vacío
            }
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return 0;   // Devuelve 0 si es -inf o está vacío
        }
    }

    private float parseFloat(String value) {
        try {
            if (value.equals("-inf") || value.isEmpty()) {
                return 0;   // Devuelve 0 si es -inf o está vacío
            }
            return Float.parseFloat(value);
        } catch (NumberFormatException e) {
            return 0;  // Devuelve 0 si es -inf o está vacío
        }
    }

}

