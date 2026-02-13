package Model;

public class Ticket {

    private int ticketId;
    private int screeningId;
    private int seatRow;
    private int seatNumber;
    private String ticketBuyer;
    private String status;

    public Ticket() {

    }

    public Ticket(int ticketId, int screeningId, int seatRow,
                  int seatNumber, String ticketBuyer) {

        this.ticketId = ticketId;
        this.screeningId = screeningId;
        this.seatRow = seatRow;
        this.seatNumber = seatNumber;
        this.ticketBuyer = ticketBuyer;
    }

    public Ticket(int screeningId, int seatRow,
                  int seatNumber, String ticketBuyer) {

        this.screeningId = screeningId;
        this.seatRow = seatRow;
        this.seatNumber = seatNumber;
        this.ticketBuyer = ticketBuyer;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public int getScreeningId() {
        return screeningId;
    }

    public void setScreeningId(int screeningId) {
        this.screeningId = screeningId;
    }

    public int getSeatRow() {
        return seatRow;
    }

    public void setSeatRow(int seatRow) {
        this.seatRow = seatRow;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public String getTicketBuyer() {
        return ticketBuyer;
    }

    public void setTicketBuyer(String ticketBuyer) {
        this.ticketBuyer = ticketBuyer;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}