package dataBase.studioRepositoryMySql;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class PreparedStmt {


    static PreparedStatement PreparedStatementForSaveOne(Connection conn, String name) throws SQLException {
        String sql = "INSERT INTO `studio` (`name`) VALUES (?);";
        PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        pstmt.setString(1, name);

        return pstmt;
    }



    static PreparedStatement PreparedStatementForFindOneById(Connection conn, Integer id) throws SQLException {
        String sql = "SELECT * FROM `studio` WHERE id = ? LIMIT 1;";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, id);
        return pstmt;
    }



    static PreparedStatement PreparedStatementForUpdateOneById(Connection conn, Integer whereId, String name) throws SQLException {
        String sql = "UPDATE `studio` SET `name` = ? WHERE (`id` = ?);";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, name);
        pstmt.setInt(2, whereId);
        return pstmt;
    }


}
