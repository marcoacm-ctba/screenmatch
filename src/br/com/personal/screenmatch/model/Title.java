package br.com.personal.screenmatch.model;

public class Title {
    private String name;
    private int releaseYear;

    private boolean includedInPlan;
    private double sumOfRatings;
    private int amountRatings;
    private int runtimeInMinutes;

    public Title() {}

    public Title(String name, int releaseYear, boolean includedInPlan, int runtimeInMinutes) {
        this.name = name;
        this.releaseYear = releaseYear;
        this.includedInPlan = includedInPlan;
        this.runtimeInMinutes = runtimeInMinutes;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public boolean isIncludedInPlan() {
        return includedInPlan;
    }

    public void setIncludedInPlan(boolean includedInPlan) {
        this.includedInPlan = includedInPlan;
    }

    public int getAmountRatings() {
        return amountRatings;
    }

    public int getRuntimeInMinutes() {
        return runtimeInMinutes;
    }

    public void setRuntimeInMinutes(int runtimeInMinutes) {}

    public void showDetails() {
        IO.println("Title: " + name);
        IO.println("Release Year: " + releaseYear);
        IO.println("Included in your plan: " + includedInPlan);
        IO.println("Runtime in minutes: " + getRuntimeInMinutes());
    }

    public void rate(double rating) {
        sumOfRatings += rating;
        amountRatings++;
    }

    public double averageRating() {
        return sumOfRatings / amountRatings;
    }
}
