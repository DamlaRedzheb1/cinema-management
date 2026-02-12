package Model;

import java.time.LocalDateTime;

public class Screening {

    private int screeningId;
    private int hallId;
    private int movieId; // COMBO_BOX - movieId + movieName -> DTO
    private LocalDateTime startTime;
    private String status;

    public Screening() {}

    public Screening(int screeningId, int hallId, int movieId, LocalDateTime startTime, String status) {

        this.screeningId = screeningId;
        this.hallId = hallId;
        this.movieId = movieId;
        this.startTime = startTime;
        this.status = status;
    }

    public Screening(int hallId, int movieId, LocalDateTime startTime, String status) {

        this.hallId = hallId;
        this.movieId = movieId;
        this.startTime = startTime;
        this.status = status;
    }

    public int getScreeningId() {
        return screeningId;
    }

    public void setScreeningId(int screeningId) {
        this.screeningId = screeningId;
    }

    public int getHallId() {
        return hallId;
    }

    public void setHallId(int hallId) {
        this.hallId = hallId;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
