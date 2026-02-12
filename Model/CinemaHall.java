package Model;

public class CinemaHall {

    private int hallId;
    private int cinemaId;
    private String screenStandard; //COMBO_BOX
    private int capacity;
    private int hallRows;
    private int hallColumns;
    private String status;

    public CinemaHall() {}

    public CinemaHall(int hallId, int cinemaId, String screenStandard,
                      int capacity, int hallRows, int hallColumns, String status) {

        this.hallId = hallId;
        this.cinemaId = cinemaId;
        this.screenStandard = screenStandard;
        this.capacity = capacity;
        this.hallRows = hallRows;
        this.hallColumns = hallColumns;
        this.status = status;
    }

    public CinemaHall(int cinemaId, String screenStandard, int capacity,
                      int hallRows, int hallColumns, String status) {

        this.cinemaId = cinemaId;
        this.screenStandard = screenStandard;
        this.capacity = capacity;
        this.hallRows = hallRows;
        this.hallColumns = hallColumns;
        this.status = status;
    }

    public int getHallId() {
        return hallId;
    }

    public void setHallId(int hallId) {
        this.hallId = hallId;
    }

    public int getCinemaId() {
        return cinemaId;
    }

    public void setCinemaId(int cinemaId) {
        this.cinemaId = cinemaId;
    }

    public String getScreenStandard() {
        return screenStandard;
    }

    public void setScreenStandard(String screenStandard) {
        this.screenStandard = screenStandard;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getHallRows() {
        return hallRows;
    }

    public void setHallRows(int hallRows) {
        this.hallRows = hallRows;
    }

    public int getHallColumns() {
        return hallColumns;
    }

    public void setHallColumns(int hallColumns) {
        this.hallColumns = hallColumns;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}