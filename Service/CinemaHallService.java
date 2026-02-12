package Service;

import Dto.CinemaHallResponseDto;

import java.sql.SQLException;
import java.util.List;

public interface CinemaHallService {

    public void addCinemaHall(int cinema_id, String screen_standard, int capacity,
                              int hall_rows, int hall_columns, String status)
            throws SQLException;

    //public void update(int id, Cinema cinema) throws SQLException; -> UPDATE ЗА ИМЕТО И АДРЕСА, ALTER TABLE cinema WHERE name/address == ***;

    public void findAllInCinema(int cinemaId) throws SQLException;

    public void findById(int hallId) throws SQLException;

    public void delete(int hallId) throws SQLException;
}
