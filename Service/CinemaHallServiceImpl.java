package Service;

import Dao.CinemaHallRepository;
import Model.CinemaHall;

import java.sql.SQLException;

public class CinemaHallServiceImpl implements CinemaHallService {

    private final CinemaHallRepository repository;

    public CinemaHallServiceImpl(CinemaHallRepository repository) {
        this.repository = repository;
    }

    @Override
    public void addCinemaHall(int cinema_id, String screen_standard,
                              int capacity, int hall_rows, int hall_columns, String status) throws SQLException {
        if(cinema_id <= 0) {
            throw new IllegalArgumentException("Must be > and not equal to 0");
        } else if(screen_standard == null || screen_standard.isBlank()) {
            throw new IllegalArgumentException("Must have screen_standard");
        } else if(capacity <= 0) {
            throw new IllegalArgumentException("Must be > and not equal to 0");
        } else if (hall_rows <= 0) {
            throw new IllegalArgumentException("Rows must be > and not equal 0");
        } else if (hall_columns <= 0 ) {
            throw new IllegalArgumentException("Columns must be > and not equal to 0");
        }

        CinemaHall hall = new CinemaHall(cinema_id, screen_standard, capacity, hall_rows, hall_columns, status);

        repository.create(hall);
    }

    @Override
    public void findAllInCinema(int cinemaId) throws SQLException {
        repository.findAll(cinemaId);
    }

    @Override
    public void findById(int hallId) throws SQLException {
        repository.findById(hallId);
    }

    @Override
    public void delete(int hallId) throws SQLException {
        repository.delete(hallId);
    }
}
