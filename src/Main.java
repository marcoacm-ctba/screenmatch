import br.com.personal.screenmatch.model.Episode;
import br.com.personal.screenmatch.model.Movie;
import br.com.personal.screenmatch.model.TVSerie;
import calc.FilterPopularityScore;
import calc.TimeCalculator;

public class Main {

    static void main() {
        Movie matrix = new Movie("Matrix", 1999, 135, true);
        matrix.rate(9);
        matrix.rate(8.5);
        matrix.rate(9.5);

        matrix.showDetails();
        IO.println("Average rating: "+matrix.averageRating());

        TVSerie lost = new TVSerie("Lost", 2000, true,
                10, 20, 50);
        lost.showDetails();

        TimeCalculator calculator = new TimeCalculator();
        calculator.add(matrix);
        calculator.add(lost);
        System.out.println("Total time: " + calculator.getTotalTime());

        FilterPopularityScore filter = new FilterPopularityScore();
        filter.filter(matrix);

        Episode episodeLost = new Episode(1, "The beginning", lost, 350);
        filter.filter(episodeLost);
    }
}
