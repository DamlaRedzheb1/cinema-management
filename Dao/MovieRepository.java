package Dao;

import Model.Cinema;
import Model.Movie;

import java.sql.SQLException;
import java.util.List;

public interface MovieRepository {

    public void save(Movie movie) throws SQLException;

    //public void update(int id, Cinema cinema) throws  SQLException; -> UPDATE ЗА ИМЕТО И АДРЕСА, ALTER TABLE cinema WHERE name/address == ***;

    public List<Movie> findAllByGenre(String genre) throws SQLException;

    public void findById(int id) throws SQLException;

    public void delete(int id) throws SQLException;
}
