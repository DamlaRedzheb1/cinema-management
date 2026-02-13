package Service;

import Model.Movie;

import java.sql.SQLException;
import java.util.List;

public interface MovieService {

    public void create(int movieId, String movieTitle, int durationInMinutes,
                       String genre, String status) throws SQLException;

    //public void update(int id, Cinema cinema) throws  SQLException; -> UPDATE ЗА ИМЕТО И АДРЕСА, ALTER TABLE cinema WHERE name/address == ***;

    public List<Movie> findAllByGenre(String genre) throws SQLException;

    public void findById(int movieId) throws SQLException;

    public void delete(int movieId) throws SQLException;
}
