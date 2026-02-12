package Dao;

import Model.Movie;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MovieRepositoryImpl implements MovieRepository {

    private java.sql.Connection connection;

    public MovieRepositoryImpl(Connection connection) {

        this.connection = connection;
    }
    @Override
    public void save(Movie movie) throws SQLException {
        String sql = "INSERT INTO movie(movie_id, movie_title, duration_in_minutes, genre, status) VALUES(?, ?, ?, ?, ?)";

        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setInt(1, movie.getMovieId());
        stmt.setString(2, movie.getMovieTitle());
        stmt.setInt(3, movie.getDurationInMinutes());
        stmt.setString(4, movie.getGenre());
        stmt.setString(5, movie.getStatus());

        stmt.executeUpdate();
    }

    @Override
    public void findById(int id) throws SQLException {
        String sql = "SELECT * FROM movie WHERE movie_id = ?";

        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setInt(1, id);

        stmt.executeUpdate();
    }

    @Override
    public void delete(int id) throws SQLException {
        String sql = "UPDATE movie SET status = not_active WHERE movie_id = ?";

        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setInt(1, id);

        stmt.executeUpdate();
    }
}
