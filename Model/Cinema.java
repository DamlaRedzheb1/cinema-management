package Model;

public class Cinema {

    private int cinemaId;
    private String cinemaName;
    private String address;
    private String status;

    public Cinema() {

    }

    public Cinema(int cinemaId, String cinemaName, String address, String status) {

        this.cinemaId = cinemaId;
        this.cinemaName = cinemaName;
        this.address = address;
        this.status = status;
    }

    public Cinema(String cinemaName, String address, String status) {

        this.cinemaName = cinemaName;
        this.address = address;
        this.status = status;
    }

    public int getCinemaId() {
        return cinemaId;
    }

    public void setCinemaId(int cinemaId) {
        this.cinemaId = cinemaId;
    }

    public String getCinemaName() {
        return cinemaName;
    }

    public void setCinemaName(String cinemaName) {
        this.cinemaName = cinemaName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
