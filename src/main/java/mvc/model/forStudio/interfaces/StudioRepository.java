package mvc.model.forStudio.interfaces;

import java.sql.SQLException;
import java.util.Optional;
import mvc.model.entities.Studio;

public interface StudioRepository {
    int saveOne(String name) throws SQLException;
    Optional<Studio> findOneById(int id) throws SQLException;
    void updateNameById(int id, String name) throws SQLException;
}
