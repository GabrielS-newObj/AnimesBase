package dataBase.animeRepositoryMySql;

import dataBase.MysqlConnection;
import mvc.model.entities.Anime;
import mvc.model.forAnime.exceptions.AnimeNotFoundException;
import mvc.model.forAnime.exceptions.AnimeNotSavedException;
import mvc.model.forAnime.exceptions.DuplicateAnimeException;
import mvc.model.forAnime.interfaces.AnimeRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class RepositoryAnime implements AnimeRepository {


    @Override
    public void saveOne(Anime anime) throws SQLException {
        try (Connection conn = MysqlConnection.getConnection();
             PreparedStatement pstmt = PreparedStmt.preparedStatementForSaveOne(conn, anime)) {

            pstmt.executeUpdate();

        } catch (SQLIntegrityConstraintViolationException e) {
            switch (e.getErrorCode()) {
                case 1062 -> throw new DuplicateAnimeException(anime.getName());
                case 1452 -> throw new AnimeNotSavedException("studio id " + anime.getStudioId() + " not found");
                default   -> throw new AnimeNotSavedException();
            }
        } catch (SQLException e) {
            throw new AnimeNotSavedException();
        }
    }


    @Override
    public Optional<Anime> findOneById(int id) throws SQLException {
        try (Connection conn = MysqlConnection.getConnection();
             PreparedStatement ps = PreparedStmt.preparedStatementForFindOneById(conn, id);
             ResultSet rs = ps.executeQuery()) {

            if (!rs.next()) return Optional.empty();

            return Optional.of(Anime.builder()
                    .id(rs.getInt("id"))
                    .name(rs.getString("name"))
                    .studioId(rs.getInt("studioId"))
                    .build());
        }
    }


    @Override
    public List<Anime> findAllByName(String name) throws SQLException {
        List<Anime> list = new ArrayList<>();

        try (Connection conn = MysqlConnection.getConnection();
             PreparedStatement pstmt = PreparedStmt.preparedStatementForFindAllByName(conn, name);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                list.add(Anime.builder()
                        .id(rs.getInt("id"))
                        .name(rs.getString("name"))
                        .studioId(rs.getInt("studioId"))
                        .build());
            }
        }
        return list;
    }


    @Override
    public void updateNameById(int id, String name) throws SQLException {

        if (findOneById(id).isEmpty()) throw new AnimeNotFoundException(id);

        try (Connection conn = MysqlConnection.getConnection();
             PreparedStatement pstmt = PreparedStmt.preparedStatementForUpdateOneById(conn, id, name)) {

            pstmt.executeUpdate();

        } catch (SQLIntegrityConstraintViolationException e) {
            if (e.getErrorCode() == 1062) throw new DuplicateAnimeException(name);
            throw e;
        }
    }


    @Override
    public void deleteOneById(int id) throws SQLException {
        try (Connection conn = MysqlConnection.getConnection();
             PreparedStatement pstmt = PreparedStmt.preparedStatementForDeleteOne(conn, id)) {

            if (pstmt.executeUpdate() == 0) throw new AnimeNotFoundException(id);
        }
    }
}
