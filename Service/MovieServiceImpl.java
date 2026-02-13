package Service;

import Dao.MovieRepository;
import Model.Movie;

import java.sql.SQLException;
import java.util.List;

public class MovieServiceImpl implements MovieService {

    private final MovieRepository repository;

    public MovieServiceImpl(MovieRepository repository) {
        this.repository = repository;
    }

    @Override
    public void create(int movieId, String movieTitle, int durationInMinutes,
                       String genre, String status) throws SQLException {
        if(movieId <= 0) {
            throw new IllegalArgumentException("Must be > and not equal to 0");
        } else if(movieTitle == null || movieTitle.isBlank()) {
            throw new IllegalArgumentException("Must have screen_standard");
        } else if(durationInMinutes <= 0) {
            throw new IllegalArgumentException("Must be > and not equal to 0");
        } else if (genre == null || genre.isBlank()) {
            throw new IllegalArgumentException("Rows must be > and not equal 0");
        }

        Movie movie = new Movie(movieId, movieTitle, durationInMinutes, genre, status);

        repository.save(movie);
    }

    @Override
    public List<Movie> findAllByGenre(String genre) throws SQLException {
        return repository.findAllByGenre(genre);
    }

    @Override
    public void findById(int movieId) throws SQLException {
        repository.findById(movieId);
    }

    @Override
    public void delete(int movieId) throws SQLException {
        repository.delete(movieId);
    }
}
