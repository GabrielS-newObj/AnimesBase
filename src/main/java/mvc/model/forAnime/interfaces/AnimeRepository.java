package mvc.model.forAnime.interfaces;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import mvc.model.entities.Anime;

public interface AnimeRepository {
    void saveOne(Anime anime) throws SQLException;
    Optional<Anime> findOneById(int id) throws SQLException;
    List<Anime> findAllByName(String name) throws SQLException;
    void updateNameById(int id, String name) throws SQLException;
    void deleteOneById(int id) throws SQLException;
}