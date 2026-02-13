package Dao;

import Model.Movie;
import Model.Screening;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ScreeningRepositoryImpl implements ScreeningRepository {

    private Connection connection;

    public ScreeningRepositoryImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void save(Screening screening) throws SQLException {
        String sql = "INSERT INTO screening(screening_id, hall_id, movie_id, start_time, status) VALUES(?, ?, ?, ?, ?)";

        PreparedStatement stmt = connection.prepareStatement(sql);



        stmt.setInt(1, screening.getScreeningId());
        stmt.setInt(2, screening.getHallId());
        stmt.setInt(3, screening.getMovieId());
        stmt.setObject(4, screening.getStartTime());
        stmt.setString(5, screening.getStatus());

        stmt.executeUpdate();
    }

    @Override
    public List<Screening> findAllByDate(LocalDateTime startTime) throws SQLException {
        String sql = "SELECT * FROM screening WHERE start_time = ?";

        Statement stmt = connection.createStatement();

        ResultSet rs = stmt.executeQuery(sql);

        List<Screening> screenings = new ArrayList<>();

        while(rs.next()) {
            Screening screening = new Screening(
                    rs.getInt("screening_id"),
                    rs.getInt("hall_id"),
                    rs.getInt("movie_id"),
                    rs.getTimestamp("start_time").toLocalDateTime(),
                    rs.getString("status")
            );

            screenings.add(screening);
        }

        return screenings;
    }

    @Override
    public void findById(int id) throws SQLException {
        String sql = "SELECT * FROM screening WHERE screening_id = ?";

        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setInt(1, id);

        stmt.executeUpdate();
    }

    @Override
    public void delete(int id) throws SQLException {
        String sql = "UPDATE screening status = not_active WHERE screening_id = ?";

        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setInt(1, id);

        stmt.executeUpdate();
    }
}
