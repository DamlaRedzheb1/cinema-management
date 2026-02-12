package Service;

import Dao.CinemaRepositoryImpl;
import Model.Cinema;

import java.sql.SQLException;

public class CinemaServiceImpl implements CinemaService {

    private final CinemaRepositoryImpl repository;

    public CinemaServiceImpl(CinemaRepositoryImpl repository) {
        this.repository = repository;
    }

    @Override
    public void addCinema(String cinemaName, String address, String status) throws SQLException {

        if (cinemaName == null || cinemaName.isBlank()) {
            throw new IllegalArgumentException("You must put name");
        }

        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("You must put address");
        }

        Cinema cinema = new Cinema(cinemaName, address, status);

        repository.save(cinema);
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
