package com.saloplay.dao;

import com.saloplay.config.DatabaseConfig;
import com.saloplay.model.Sport;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SportDao {

    public void create(String name) throws SQLException {

        String sql = "INSERT INTO sports(name) VALUES (?)";

        try (Connection conn = DatabaseConfig.getConnection();

             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, name);

            stmt.executeUpdate();

        }

    }

    public List<Sport> findAll() throws SQLException {

        String sql = "SELECT id, name FROM sports ORDER BY id DESC";

        List<Sport> list = new ArrayList<>();

        try (Connection conn = DatabaseConfig.getConnection();

             PreparedStatement stmt = conn.prepareStatement(sql);

             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                list.add(new Sport(rs.getInt("id"), rs.getString("name")));

            }

        }

        return list;

    }

    public Sport findById(int id) throws SQLException {

        String sql = "SELECT id, name FROM sports WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();

             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) return new Sport(rs.getInt("id"), rs.getString("name"));

            }

        }

        return null;

    }

    public boolean update(int id, String name) throws SQLException {

        String sql = "UPDATE sports SET name = ? WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();

             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, name);

            stmt.setInt(2, id);

            return stmt.executeUpdate() > 0;

        }

    }

    public boolean delete(int id) throws SQLException {

        String sql = "DELETE FROM sports WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();

             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            return stmt.executeUpdate() > 0;

        }

    }
}
