package br.com.personal.screenmatch.model;

public class Movie extends Title {

    public Movie() {
    }

    public Movie(String name, int releaseYear, int runtimeInMinutes, boolean includedInPlan) {
        super(name, releaseYear, includedInPlan,  runtimeInMinutes);
    }
}
