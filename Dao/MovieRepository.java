package Dao;

import Model.Cinema;
import Model.Movie;

import java.sql.SQLException;

public interface MovieRepository {

    public void save(Movie movie) throws SQLException;

    //public void update(int id, Cinema cinema) throws  SQLException; -> UPDATE ЗА ИМЕТО И АДРЕСА, ALTER TABLE cinema WHERE name/address == ***;

    public void findById(int id) throws SQLException;

    public void delete(int id) throws SQLException;
}
