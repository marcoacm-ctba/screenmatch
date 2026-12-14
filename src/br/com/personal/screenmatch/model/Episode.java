package br.com.personal.screenmatch.model;

import calc.Ratable;

public class Episode implements Ratable {
    private int identifier;
    private String name;
    private TVSerie serie;
    private int amountViews;

    public Episode() {
    }

    public Episode(int identifier, String name, TVSerie serie, int amountViews) {
        this.identifier = identifier;
        this.name = name;
        this.serie = serie;
        this.amountViews = amountViews;
    }

    public int getIdentifier() {
        return identifier;
    }

    public void setIdentifier(int identifier) {
        this.identifier = identifier;
    }

    public String getName() {
        return serie.getName() + " - Episode " + identifier + ":" + name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public TVSerie getSerie() {
        return serie;
    }

    public void setSerie(TVSerie serie) {
        this.serie = serie;
    }

    public int getAmountViews() {
        return amountViews;
    }

    public void setAmountViews(int amountViews) {
        this.amountViews = amountViews;
    }

    @Override
    public int getRating() {
        if(amountViews >= 400)
            return 4;
        else return 2;
    }
}
