package Dao;

import Model.Movie;
import Model.Screening;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface ScreeningRepository {
    public void save(Screening screening) throws SQLException;

    //public void update(int id, Cinema cinema) throws  SQLException; -> UPDATE ЗА ИМЕТО И АДРЕСА, ALTER TABLE cinema WHERE name/address == ***;

    public List<Screening> findAllByDate(LocalDateTime startTime) throws SQLException;

    public void findById(int id) throws SQLException;

    public void delete(int id) throws SQLException;
}
