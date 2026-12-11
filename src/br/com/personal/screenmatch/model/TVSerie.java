package br.com.personal.screenmatch.model;

public class TVSerie extends Title {
    private int seasons;
    private int episodesPerSeason;
    private int minutesPerEpisode;

    public TVSerie(int seasons) {
        this.seasons = seasons;
    }

    public TVSerie(String name, int releaseYear, boolean includedInPlan, int seasons,  int episodesPerSeason, int minutesPerEpisode) {
        super(name, releaseYear, includedInPlan);
        this.seasons = seasons;
        this.episodesPerSeason = episodesPerSeason;
        this.minutesPerEpisode = minutesPerEpisode;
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

    public void showDetails() {
        super.showDetails();
        IO.println("Seasons: " + seasons);
        IO.println("Episodes per Season: " + episodesPerSeason);
        IO.println("Minutes per Episode: " + minutesPerEpisode);
    }
}
