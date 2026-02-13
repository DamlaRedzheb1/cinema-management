package Service;

import Dao.TicketRepository;
import Model.Ticket;

import java.sql.SQLException;

public class TicketServiceImpl implements TicketService {

    private final TicketRepository repository;

    public TicketServiceImpl(TicketRepository repository) {
        this.repository = repository;
    }

    @Override
    public void create(int ticketId, int screeningId, int seatRow, int searNumber, String ticketBuyer) throws SQLException {
        if(ticketId <= 0) {
            throw new IllegalArgumentException("Must be > and not equal to 0");
        } else if(screeningId <= 0) {
            throw new IllegalArgumentException("Must be > and not equal to 0");
        } else if(seatRow <= 0) {
            throw new IllegalArgumentException("Must be > and not equal to 0");
        } else if (searNumber <= 0) {
            throw new IllegalArgumentException("Must be > and not equal 0");
        } else if (ticketBuyer == null || ticketBuyer.isBlank() ) {
            throw new IllegalArgumentException("Must name the buyer");
        }

        Ticket ticket = new Ticket(ticketId, screeningId, seatRow, searNumber, ticketBuyer);

        repository.create(ticket);
    }

    @Override
    public void findById(int id) throws SQLException {
        repository.findById(id);
    }

    @Override
    public void findAllByScreening(int screeningId) throws SQLException {
        repository.findAllByScreening(screeningId);
    }

    /*
    @Override
    public void delete(int id) throws SQLException {
        repository.delete(id);
    }

     */
}
