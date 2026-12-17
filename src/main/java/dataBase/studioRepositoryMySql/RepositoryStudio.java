package dataBase.studioRepositoryMySql;

import dataBase.MysqlConnection;
import mvc.model.entities.Studio;
import mvc.model.forStudio.exceptions.DuplicateStudioException;
import mvc.model.forStudio.exceptions.StudioNotFoundException;
import mvc.model.forStudio.exceptions.StudioNotSavedException;
import mvc.model.forStudio.interfaces.StudioRepository;

import java.sql.*;
import java.util.Optional;


public class RepositoryStudio implements StudioRepository {


    @Override
    public int saveOne(String name) throws SQLException {
        try (Connection conn = MysqlConnection.getConnection();
             PreparedStatement pstmt = PreparedStmt.PreparedStatementForSaveOne(conn, name)) {

            pstmt.executeUpdate();

            try (ResultSet keys = pstmt.getGeneratedKeys()) {
                if (!keys.next()) throw new StudioNotSavedException();
                return keys.getInt(1);
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            if (e.getErrorCode() == 1062) throw new DuplicateStudioException(name);
            throw new StudioNotSavedException();
        } catch (SQLException e) {
            throw new StudioNotSavedException();
        }
    }


    @Override
    public Optional<Studio> findOneById(int id) throws SQLException {
        try (Connection conn = MysqlConnection.getConnection();
             PreparedStatement pstmt = PreparedStmt.PreparedStatementForFindOneById(conn, id);
             ResultSet rs = pstmt.executeQuery()) {

            if (!rs.next()) return Optional.empty();

            return Optional.of(Studio.builder()
                    .id(rs.getInt("id"))
                    .name(rs.getString("name"))
                    .build());
        }
    }


    @Override
    public void updateNameById(int id, String name) throws SQLException {

        if (findOneById(id).isEmpty()) throw new StudioNotFoundException(id);

        try (Connection conn = MysqlConnection.getConnection();
             PreparedStatement pstmt = PreparedStmt.PreparedStatementForUpdateOneById(conn, id, name)) {

            pstmt.executeUpdate();

        } catch (SQLIntegrityConstraintViolationException e) {
            if (e.getErrorCode() == 1062) throw new DuplicateStudioException(name);
            throw e;
        }
    }

}
