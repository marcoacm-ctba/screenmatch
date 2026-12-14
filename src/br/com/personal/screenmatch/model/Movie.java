package br.com.personal.screenmatch.model;

import calc.Ratable;

public class Movie extends Title implements Ratable {

    public Movie() {
    }

    public Movie(String name, int releaseYear, int runtimeInMinutes, boolean includedInPlan) {
        super(name, releaseYear, includedInPlan,  runtimeInMinutes);
    }

    @Override
    public int getRating() {
        return (int) this.averageRating()/2;
    }
}
