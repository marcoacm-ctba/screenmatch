import br.com.personal.screenmatch.model.Movie;

public class Main {

    static void main() {
        Movie matrix = new Movie("Matrix", 1999, 135, true);
        matrix.rate(9);
        matrix.rate(8.5);
        matrix.rate(9.5);

        matrix.showDetails();
        IO.println("Average rating: "+matrix.averageRating());
    }
}
