package mvc.controller;

import java.sql.SQLException;
import java.util.List;

import lombok.extern.log4j.Log4j2;
import mvc.model.forAnimeJoinStudio.AnimeJoinStudioRepository;
import mvc.model.forAnimeJoinStudio.AnimeStudioRow;

@Log4j2
public class AnimeJoinStudioService {

    private final AnimeJoinStudioRepository repository;

    public AnimeJoinStudioService(AnimeJoinStudioRepository repository) {
        this.repository = repository;
    }

    public List<AnimeStudioRow> loadRows() throws SQLException {
        try {
            return repository.findAllWithStudio();
        } catch (SQLException e) {
            log.error("Table reloading error", e);
            throw e;
        }
    }
}
