package mvc.controller;

import java.sql.SQLException;
import java.util.List;

import lombok.extern.log4j.Log4j2;
import mvc.model.entities.Anime;
import mvc.model.forAnime.exceptions.AnimeNotFoundException;
import mvc.model.forAnime.interfaces.AnimeRepository;

@Log4j2
public class AnimeService {

    private final AnimeRepository repositoryAnime;

    public AnimeService(AnimeRepository repositoryAnime) {
        this.repositoryAnime = repositoryAnime;
    }

    private static String normalize(String name) {
        return name.trim().replaceAll("\\s+", " ").toLowerCase();
    }

    public OperationResult saveOne(String name, String txtId) {
        try {
            String clean = normalize(name);
            if (clean.isEmpty() || txtId.isBlank()) throw new IllegalArgumentException("fill all fields!");

            int studioId = InputParser.parseId(txtId);

            repositoryAnime.saveOne(Anime.builder().name(clean).studioId(studioId).build());
            log.info("anime saved: {} (studio id {})", clean, studioId);
            return OperationResult.ok("successfully saved!");

        } catch (SQLException | RuntimeException e) {
            log.warn("anime not saved: {}", e.getMessage());
            return OperationResult.fail(e.getMessage());
        }
    }

    public List<Anime> findAllByName(String name) throws SQLException {
        String clean = normalize(name);
        if (clean.isEmpty()) throw new IllegalArgumentException("name is required!");

        List<Anime> list = repositoryAnime.findAllByName(clean);
        if (list.isEmpty()) throw new AnimeNotFoundException(clean);
        return list;
    }

    public Anime findOneById(String txtId) throws SQLException {
        int id = InputParser.parseId(txtId);
        return repositoryAnime.findOneById(id).orElseThrow(() -> new AnimeNotFoundException(id));
    }

    public OperationResult updateOneById(String txtId, String name) {
        try {
            String clean = normalize(name);
            if (clean.isEmpty()) throw new IllegalArgumentException("name is required!");

            int id = InputParser.parseId(txtId);

            repositoryAnime.updateNameById(id, clean);
            log.info("anime ID {} updated to {}", id, clean);
            return OperationResult.ok("anime ID successfully updated!");

        } catch (SQLException | RuntimeException e) {
            log.warn("anime ID not updated: {}", e.getMessage());
            return OperationResult.fail(e.getMessage());
        }
    }

    public OperationResult deleteOneById(int id) {
        try {
            repositoryAnime.deleteOneById(id);
            log.info("anime ID {} deleted", id);
            return OperationResult.ok("anime deleted!");

        } catch (SQLException | RuntimeException e) {
            log.warn("anime ID not deleted: {}", e.getMessage());
            return OperationResult.fail(e.getMessage());
        }
    }
}
