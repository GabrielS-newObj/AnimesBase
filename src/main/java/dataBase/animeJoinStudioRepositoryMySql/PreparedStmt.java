package dataBase.animeJoinStudioRepositoryMySql;

import dataBase.MysqlConnection;
import mvc.model.forAnimeJoinStudio.AnimeJoinStudioRepository;
import mvc.model.forAnimeJoinStudio.AnimeStudioRow;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PreparedStmt implements AnimeJoinStudioRepository {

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

    @Override
    public List<AnimeStudioRow> findAllWithStudio() throws SQLException {
        List<AnimeStudioRow> rows = new ArrayList<>();

        try (Connection conn = MysqlConnection.getConnection();
             PreparedStatement pstmt = PreparedStatementForShowAnimeStudio(conn);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                rows.add(new AnimeStudioRow(
                        rs.getInt("animeId"),
                        rs.getString("animeName"),
                        rs.getInt("studioId"),
                        rs.getString("studioName")
                ));
            }
        }

        return rows;
    }
}
