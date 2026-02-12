package Dao;

import Model.Cinema;

import java.sql.SQLException;
import java.util.List;

public interface CinemaRepository {

    public void save(Cinema cinema) throws SQLException;

    //public void update(int id, Cinema cinema) throws  SQLException; -> UPDATE ЗА ИМЕТО И АДРЕСА, ALTER TABLE cinema WHERE name/address == ***;

    public void findById(int id) throws SQLException;

    public void delete(int id) throws SQLException;
}
