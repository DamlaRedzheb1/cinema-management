package Dao;

import Dto.CinemaHallResponseDto;
import Model.CinemaHall;

import java.sql.SQLException;
import java.util.List;

public interface CinemaHallRepository {

    public void create(CinemaHall cinemaHall) throws SQLException;

    //public void update(int id, Cinema cinema) throws  SQLException; -> UPDATE ЗА ИМЕТО И АДРЕСА, ALTER TABLE cinema WHERE name/address == ***;

    public List<CinemaHallResponseDto> findAll(int cinemaId) throws SQLException;

    public void findById(int hallId) throws SQLException;

    public void delete(int hallId) throws SQLException;
}
