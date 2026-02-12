package Dto;

public class CinemaHallResponseDto {

    private int hallId;
    private String screenStandard;
    private int capacity;
    private String status;

    public CinemaHallResponseDto() {}

    public CinemaHallResponseDto(int hallId, String screenStandard, int capacity, String status) {

        this.hallId = hallId;
        this.screenStandard = screenStandard;
        this.capacity = capacity;
        this.status = status;
    }

    public int getHallId() {
        return hallId;
    }

    public void setHallId(int hallId) {
        this.hallId = hallId;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
