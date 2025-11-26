package com.back.domain.wiseSaying.repository;

import com.back.domain.Page;
import com.back.domain.wiseSaying.entity.WiseSaying;
import com.back.standard.util.DBConnector;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WiseSayingDbRepository implements WiseSayingRepository {
    private final DBConnector dbConnector;

    public WiseSayingDbRepository(){
        dbConnector = new DBConnector("localhost", "root", "lldj123414", "wisesaying");
    }

    @Override
    public void create(WiseSaying w) {
        String sql = "INSERT INTO wisesaying SET author = ?, content = ? ";
        try(Connection conn = dbConnector.getConnection();
            PreparedStatement psmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            psmt.setString(1,w.getAuthor());
            psmt.setString(2,w.getContent());
            int changedCnt = psmt.executeUpdate();
            if (changedCnt > 0) {
                try (ResultSet rs = psmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        w.setId(rs.getInt(1));
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<WiseSaying> findAll(Page page) {
        String sql = "SELECT * FROM wisesaying ORDER BY id DESC LIMIT ? OFFSET ?";
        List<WiseSaying> ls = new ArrayList<>();
        try(Connection conn = dbConnector.getConnection();
            PreparedStatement psmt = conn.prepareStatement(sql)){

            psmt.setInt(1,page.getPageSize());
            psmt.setInt(2,(page.getPageNo()-1)*page.getPageSize());
            ResultSet rs = psmt.executeQuery();

            while(rs.next()){
                WiseSaying w = new WiseSaying(
                        rs.getInt("id"),
                        rs.getString("content"),
                        rs.getString("author")
                );
                ls.add(w);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return ls;
    }

    @Override
    public List<WiseSaying> findAll() {
        String sql = "SELECT * FROM wisesaying ORDER BY id DESC";
        List<WiseSaying> ls = new ArrayList<>();
        try(Connection conn = dbConnector.getConnection();
            PreparedStatement psmt = conn.prepareStatement(sql)){
            ResultSet rs = psmt.executeQuery();

            while(rs.next()){
                WiseSaying w = new WiseSaying(
                        rs.getInt("id"),
                        rs.getString("content"),
                        rs.getString("author")
                );
                ls.add(w);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return ls;
    }

    @Override
    public WiseSaying findWiseSayingById(int id) {
        String sql = "SELECT * FROM wisesaying WHERE id = ? ";
        try(Connection conn = dbConnector.getConnection();
            PreparedStatement psmt = conn.prepareStatement(sql)){
            psmt.setInt(1,id);
            ResultSet rs = psmt.executeQuery();
            if(rs.next()){
                return new WiseSaying(
                        rs.getInt("id"),
                        rs.getString("content"),
                        rs.getString("author")
                );
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    @Override
    public void delete(WiseSaying w) {
        String sql = "DELETE FROM wisesaying WHERE id = ? ";
        try(Connection conn = dbConnector.getConnection();
            PreparedStatement psmt = conn.prepareStatement(sql)){
            psmt.setInt(1,w.getId());
            int rs = psmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<WiseSaying> findKeywordList(String keywordType, String keyword, Page page) {
        String sql = "SELECT * FROM wisesaying WHERE " + keywordType + " Like ? ORDER BY id DESC LIMIT ? OFFSET ?";

        List<WiseSaying> ls = new ArrayList<>();
        try(Connection conn = dbConnector.getConnection();
            PreparedStatement psmt = conn.prepareStatement(sql)){


            psmt.setString(1,"%" + keyword + "%");
            psmt.setInt(2,page.getPageSize());
            psmt.setInt(3,(page.getPageNo()-1)*page.getPageSize());
            ResultSet rs = psmt.executeQuery();

            while(rs.next()){
                WiseSaying w = new WiseSaying(
                        rs.getInt("id"),
                        rs.getString("content"),
                        rs.getString("author")
                );
                ls.add(w);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return ls;
    }

    @Override
    public void update(WiseSaying w, String newContent, String newAuthor) {
        String sql = "UPDATE wisesaying SET  author = ? , content = ? WHERE id = ? ";
        try(Connection conn = dbConnector.getConnection();
            PreparedStatement psmt = conn.prepareStatement(sql)){
            psmt.setString(1,newAuthor);
            psmt.setString(2,newContent);
            psmt.setInt(3,w.getId());
            int rs = psmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void truncateTable() {
        String sql = "TRUNCATE wisesaying";
        try(Connection conn = dbConnector.getConnection();
            PreparedStatement psmt = conn.prepareStatement(sql)){
            boolean rs = psmt.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
