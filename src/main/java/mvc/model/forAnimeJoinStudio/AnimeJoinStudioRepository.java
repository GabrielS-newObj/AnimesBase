package mvc.model.forAnimeJoinStudio;

import java.sql.SQLException;
import java.util.List;

public interface AnimeJoinStudioRepository {

    List<AnimeStudioRow> findAllWithStudio() throws SQLException;
}
