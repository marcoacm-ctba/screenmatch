package calc;

public class FilterPopularityScore {

    public void filter(Ratable ratable) {
        if(ratable.getRating() >= 4) {
            IO.println(ratable.getName() +  ": This is trending now");
        } else if(ratable.getRating() >= 2)
            IO.println(ratable.getName() + ": This is well rated");
        else IO.println(ratable.getName() + ": Watch this later");
    }
}
