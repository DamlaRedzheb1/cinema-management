package Service;

import Dao.CinemaRepositoryImpl;
import Model.Cinema;

import java.sql.SQLException;

public interface CinemaService {

    public void addCinema(String cinemaName, String address, String status) throws SQLException;

    //public void update(int id, Cinema cinema) throws SQLException; -> UPDATE ЗА ИМЕТО И АДРЕСА, ALTER TABLE cinema WHERE name/address == ***;

    public void findById(int id) throws SQLException;

    public void delete(int id) throws SQLException;
}
