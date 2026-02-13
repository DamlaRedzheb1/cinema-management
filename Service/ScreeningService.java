package Service;

import java.sql.SQLException;
import java.time.LocalDateTime;

public interface ScreeningService {
    public void save(int screeningId, int hallId, int movieId,
                     LocalDateTime startTime, String status) throws SQLException;

    //public void update(int id, Cinema cinema) throws  SQLException; -> UPDATE ЗА ИМЕТО И АДРЕСА, ALTER TABLE cinema WHERE name/address == ***;

    public void findAllByDate(LocalDateTime startTime) throws SQLException;

    public void findById(int id) throws SQLException;

    public void delete(int id) throws SQLException;
}
