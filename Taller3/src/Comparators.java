//Proyecto Creado en conjunto por: Juan Jose Tamayo Ospina (000193632) y Maria lucia Cadavid Martinez (000510397)
//Archivo desarrollado por Juan Jose Tamayo Ospina (000193632)
//openjdk-22

import java.util.Comparator;

//Clase Comparators usada para agrupar aquellos metodos relacionado con comparaciones

public class Comparators {

    //Metodos Comparators

    public static class productionbudgetcomparator implements Comparator<ADTMovie>{
        @Override
        public int compare(ADTMovie m1, ADTMovie m2) {return Integer.compare(m1.production_budget, m2.production_budget);}
    }

    public static class domesticgrosscomparator implements Comparator<ADTMovie>{
        @Override
        public int compare(ADTMovie m1, ADTMovie m2) {return Integer.compare(m1.domestic_gross, m2.domestic_gross);}
    }

    public static class worldwidegrosscomparator implements Comparator<ADTMovie>{
        @Override
        public int compare(ADTMovie m1, ADTMovie m2) {
            return Long.compare(m1.worldwide_gross, m2.worldwide_gross);
        }
    }

    public static class profitcomparator implements Comparator<ADTMovie>{
        @Override
        public int compare(ADTMovie m1, ADTMovie m2) {return Long.compare(m1.profit, m2.profit);}
    }

    public static class popularitycomparator implements Comparator<ADTMovie>{
        @Override
        public int compare(ADTMovie m1, ADTMovie m2) {
            return Float.compare(m1.popularity, m2.popularity);
        }
    }

    public static class voteaverangecomparator implements Comparator<ADTMovie>{
        @Override
        public int compare(ADTMovie m1, ADTMovie m2) {
            return Float.compare(m1.vote_averange, m2.vote_averange);
        }
    }

    public static class profitmargincomparator implements Comparator<ADTMovie>{
        @Override
        public int compare(ADTMovie m1, ADTMovie m2) {
            return Double.compare(m1.profit_margin, m2.profit_margin);
        }
    }

    public static class roicomparator implements Comparator<ADTMovie>{
        @Override
        public int compare(ADTMovie m1, ADTMovie m2) {
            return Double.compare(m1.roi, m2.roi);
        }
    }

    public static class pctforeigncomparator implements Comparator<ADTMovie>{
        @Override
        public int compare(ADTMovie m1, ADTMovie m2) {
            return Double.compare(m1.pct_foreign, m2.pct_foreign);
        }
    }

    public static class foreigngrosscomparator implements Comparator<ADTMovie>{
        @Override
        public int compare(ADTMovie m1, ADTMovie m2) {
            return Integer.compare(m1.foreign_gross, m2.foreign_gross);
        }
    }

    public static class votecountcomparator implements Comparator<ADTMovie>{
        @Override
        public int compare(ADTMovie m1, ADTMovie m2) {
            return Integer.compare(m1.vote_count, m2.vote_count);
        }
    }


}
