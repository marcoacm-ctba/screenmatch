package br.com.personal.screenmatch.model;

public class Movie extends Title {

    private int runtimeInMinutes;

    public Movie() {
    }

    public Movie(String name, int releaseYear, int runtimeInMinutes, boolean includedInPlan) {
        super(name, releaseYear, includedInPlan);
        this.runtimeInMinutes = runtimeInMinutes;
    }

    public int getRuntimeInMinutes() {
        return runtimeInMinutes;
    }

    public void setRuntimeInMinutes(int runtimeInMinutes) {}

    public void showDetails() {
        super.showDetails();
        IO.println("Runtime in minutes: " + runtimeInMinutes);
    }
}
