package Service;

import Model.Ticket;

import java.sql.SQLException;
import java.util.List;

public interface TicketService {
    public void create(int ticketId, int screeningId, int seatRow, int searNumber, String ticketBuyer) throws SQLException;

    //public void update(int id, Cinema cinema) throws  SQLException; -> UPDATE ЗА ИМЕТО И АДРЕСА, ALTER TABLE cinema WHERE name/address == ***;

    public void findById(int id) throws SQLException;

    public void findAllByScreening(int screeningId) throws SQLException;

    //public void delete(int id) throws SQLException;
}
