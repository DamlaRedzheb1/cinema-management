package Dao;

import Model.Cinema;

import java.sql.*;

public class CinemaRepositoryImpl implements CinemaRepository{

    private Connection connection;

    public CinemaRepositoryImpl(Connection connection) {

        this.connection = connection;
    }


    @Override
    public void save(Cinema cinema) throws SQLException {
        String sql = "INSERT INTO cinema(cinema_name, address, status) VALUES(?, ?, ?)";

        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setString(1,cinema.getCinemaName());
        stmt.setString(2, cinema.getAddress());
        stmt.setString(3, cinema.getStatus());

        stmt.executeUpdate();
    }

    @Override
    public void findById(int id) throws SQLException {
        String sql = "SELECT * FROM cinema WHERE cinema_id = ?";

        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setInt(1, id);

        stmt.executeUpdate();
    }

    @Override
    public void delete(int id) throws SQLException {
        String sql = "UPDATE cinema SET status = not_active WHERE cinema_id = ?";

        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setInt(1, id);

        stmt.executeUpdate();
    }
}
