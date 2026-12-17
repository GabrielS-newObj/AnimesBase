package dataBase.animeRepositoryMySql;

import mvc.model.entities.Anime;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public final class PreparedStmt {

    static PreparedStatement preparedStatementForSaveOne(Connection conn, Anime anime) throws SQLException {
        String sql = "INSERT INTO `anime` (`name`, `studioId`) VALUES (?, ?);";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, anime.getName());
        pstmt.setInt(2, anime.getStudioId());
        return pstmt;
    }


    static PreparedStatement preparedStatementForFindOneById(Connection conn, Integer id) throws SQLException {
        String sql = "SELECT * FROM anime WHERE id = ? LIMIT 1;";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, id);
        return pstmt;
    }



    static PreparedStatement preparedStatementForFindAllByName(Connection conn, String name) throws SQLException {
        String sql = "SELECT * FROM anime WHERE name LIKE ?;";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, "%" + escapeLike(name) + "%");
        return pstmt;
    }



    static PreparedStatement preparedStatementForUpdateOneById(Connection conn, Integer id, String name) throws SQLException {
        String sql = "UPDATE `anime` SET `name` = ? WHERE (`id` = ?);";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, name);
        pstmt.setInt(2, id);
        return pstmt;
    }



    static PreparedStatement preparedStatementForDeleteOne(Connection conn, Integer id) throws SQLException {
        String sql = "DELETE FROM `anime` WHERE id = ?;";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, id);
        return pstmt;
    }




    static String escapeLike(String term) {
        return term.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
    }
}
