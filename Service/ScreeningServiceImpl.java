package Service;

import Dao.ScreeningRepository;
import Model.Screening;

import java.sql.SQLException;
import java.time.LocalDateTime;

public class ScreeningServiceImpl implements ScreeningService {

    private final ScreeningRepository repository;

    public ScreeningServiceImpl(ScreeningRepository repository) {
        this.repository = repository;
    }

    @Override
    public void save(int screeningId, int hallId, int movieId, LocalDateTime startTime, String status) throws SQLException {
        if(screeningId <= 0) {
            throw new IllegalArgumentException("Must be > and not equal to 0");
        } else if(hallId <= 0) {
            throw new IllegalArgumentException("Must be > and not equal to 0");
        } else if(movieId <= 0) {
            throw new IllegalArgumentException("Must be > and not equal to 0");
        }

        Screening screening = new Screening(screeningId, hallId, movieId, startTime, status);

        repository.save(screening);
    }

    @Override
    public void findAllByDate(LocalDateTime startTime) throws SQLException {
        repository.findAllByDate(startTime);
    }

    @Override
    public void findById(int id) throws SQLException {
        repository.findById(id);
    }

    @Override
    public void delete(int id) throws SQLException {
        repository.delete(id);
    }
}
