package Dao;

import Model.Screening;
import Model.Ticket;

import java.sql.SQLException;
import java.util.List;

public interface TicketRepository {

    public void create(Ticket ticket) throws SQLException;

    //public void update(int id, Cinema cinema) throws  SQLException; -> UPDATE ЗА ИМЕТО И АДРЕСА, ALTER TABLE cinema WHERE name/address == ***;

    public void findById(int id) throws SQLException;

    public List<Ticket> findAllByScreening(int screeningId) throws SQLException;

    //public void delete(int id) throws SQLException;
}
