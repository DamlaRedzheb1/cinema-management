package Dao;

import Model.Ticket;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketRepositoryImpl implements TicketRepository {

    private Connection connection;

    public TicketRepositoryImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void create(Ticket ticket) throws SQLException {
        String sql = "INSERT INTO ticket(ticket_id, screening_id, seat_row, seat_number, ticket_buyer) VALUES(?, ?, ?, ?, ?)";

        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setInt(1, ticket.getTicketId());
        stmt.setInt(2, ticket.getScreeningId());
        stmt.setInt(3, ticket.getSeatRow());
        stmt.setInt(4, ticket.getSeatNumber());
        stmt.setString(5, ticket.getTicketBuyer());

        stmt.executeUpdate();
    }

    @Override
    public void findById(int id) throws SQLException {
        String sql = "SELECT * FROM ticket WHERE ticket_id = ?";

        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setInt(1, id);

        stmt.executeUpdate();
    }

    @Override
    public List<Ticket> findAllByScreening(int screeningId) throws SQLException {
        String sql = "SELECT * FROM ticket WHERE screening_id = ?";

        Statement stmt = connection.createStatement();

        ResultSet rs = stmt.executeQuery(sql);

        List<Ticket> tickets = new ArrayList<>();

        while(rs.next()) {
            Ticket ticket = new Ticket(
                    rs.getInt("ticket_id"),
                    rs.getInt("screening_id"),
                    rs.getInt("seat_row"),
                    rs.getInt("seat_number"),
                    rs.getString("ticket_buyer")
            );

            tickets.add(ticket);
        }

        return tickets;
    }

    /*
    @Override
    public void delete(int id) throws SQLException {
        String sql = "UPDATE ticket SET status = used WHERE ticket_id = ?";

        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setInt(1, id);

        stmt.executeUpdate();
    }

     */
}
