package Dao;

import Dto.CinemaHallResponseDto;
import Model.CinemaHall;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CinemaHallRepositoryImpl implements CinemaHallRepository {

    private Connection connection;

    public CinemaHallRepositoryImpl() {}

    public CinemaHallRepositoryImpl(Connection connection) {

        this.connection = connection;
    }

    @Override
    public void create(CinemaHall cinemaHall) throws SQLException {
        String sql =
                "INSERT INTO cinema_hall(cinema_id, screen_standard, capacity, hall_rows, hall_columns, status) " +
                        "VALUES(?, ?, ?, ?, ?, ?)";

        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setInt(1, cinemaHall.getCinemaId());
        stmt.setString(2, cinemaHall.getScreenStandard());
        stmt.setInt(3, cinemaHall.getCapacity());
        stmt.setInt(4, cinemaHall.getHallRows());
        stmt.setInt(5, cinemaHall.getHallColumns());
        stmt.setString(6, cinemaHall.getStatus());

        stmt.executeUpdate();
    }

    @Override
    public List<CinemaHallResponseDto> findAll(int cinemaId) throws SQLException {
        String sql = "SELECT * FROM cinema_hall WHERE cinemaId = ?";

        Statement stmt = connection.createStatement();

        ResultSet rs = stmt.executeQuery(sql);

        List<CinemaHallResponseDto> halls = new ArrayList<>();

        while(rs.next()) {
            CinemaHallResponseDto hall = new CinemaHallResponseDto(
                    rs.getInt("hall_id"),
                    rs.getString("screen_standard"),
                    rs.getInt("capacity"),
                    rs.getString("status")
            );

            halls.add(hall);
        }

        return halls;
    }

    @Override
    public void findById(int hallId) throws SQLException {
        String sql = "SELECT * FROM cinema_hall WHERE hall_id = ?";

        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setInt(1, hallId);

        stmt.executeUpdate();
    }

    @Override
    public void delete(int hallId) throws SQLException {
        String sql = "UPDATE cinema_hall SET status = not_active WHERE hall_id = ?";

        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setInt(1, hallId);

        stmt.executeUpdate();
    }
}
