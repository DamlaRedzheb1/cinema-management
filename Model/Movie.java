package Model;

public class Movie {

    private int movieId;
    private String movieTitle;
    private int durationInMinutes;
    private String genre; //COMBO_BOX
    private String status;

    public Movie() {}

    public Movie(int movieId, String movieTitle, int durationInMinutes, String genre, String status) {

        this.movieId = movieId;
        this.movieTitle = movieTitle;
        this.durationInMinutes = durationInMinutes;
        this.genre = genre;
        this.status = status;
    }
    public Movie(String movieTitle, int durationInMinutes, String genre, String status) {

        this.movieTitle = movieTitle;
        this.durationInMinutes = durationInMinutes;
        this.genre = genre;
        this.status = status;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public void setMovieTitle(String movieTitle) {
        this.movieTitle = movieTitle;
    }

    public int getDurationInMinutes() {
        return durationInMinutes;
    }

    public void setDurationInMinutes(int durationInMinutes) {
        this.durationInMinutes = durationInMinutes;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}