package dataBase.animeJoinStudioRepositoryMySql;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PreparedStmt {

    static PreparedStatement PreparedStatementForShowAnimeStudio(Connection conn) throws SQLException {
        String sql =
                """
                SELECT
                    a.id AS animeId,
                    a.name AS animeName,
                    s.id AS studioId,
                    s.name AS studioName
                FROM studio s
                LEFT JOIN anime a
                ON a.studioId = s.id
                ORDER BY s.id, a.id;
                """;

        PreparedStatement pstmt = conn.prepareStatement(sql, ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);
        return pstmt;
    }

}
