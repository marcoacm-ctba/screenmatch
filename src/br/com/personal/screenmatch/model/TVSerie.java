package br.com.personal.screenmatch.model;

import calc.Ratable;

import java.io.Serializable;

public class TVSerie extends Title {
    private int seasons;
    private int episodesPerSeason;
    private int minutesPerEpisode;

    public TVSerie(int seasons) {
        this.seasons = seasons;
    }

    public TVSerie(String name, int releaseYear, boolean includedInPlan, int seasons,  int episodesPerSeason, int minutesPerEpisode) {
        this.seasons = seasons;
        this.episodesPerSeason = episodesPerSeason;
        this.minutesPerEpisode = minutesPerEpisode;
        var totalRuntime = seasons * episodesPerSeason;
        super(name, releaseYear, includedInPlan, totalRuntime);
    }

    public int getSeasons() {
        return seasons;
    }

    public void setSeasons(int seasons) {
        this.seasons = seasons;
    }

    public int getEpisodesPerSeason() {
        return episodesPerSeason;
    }

    public void setEpisodesPerSeason(int episodesPerSeason) {
        this.episodesPerSeason = episodesPerSeason;
    }

    public int getMinutesPerEpisode() {
        return minutesPerEpisode;
    }

    public void setMinutesPerEpisode(int minutesPerEpisode) {
        this.minutesPerEpisode = minutesPerEpisode;
    }

    @Override
    public int getRuntimeInMinutes() {
        return seasons * episodesPerSeason * minutesPerEpisode;
    }

    public void showDetails() {
        super.showDetails();
        IO.println("Seasons: " + seasons);
        IO.println("Episodes per Season: " + episodesPerSeason);
        IO.println("Minutes per Episode: " + minutesPerEpisode);
    }
}
