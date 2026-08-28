package soulup.chalengeecopulse.dao;

import soulup.chalengeecopulse.connection.DatabaseConnection;
import soulup.chalengeecopulse.model.Mission;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MissionDao implements CrudDao<Mission> {
    @Override
    public Mission create(Mission mission) {
        String sql = "INSERT INTO missions (title, description, category, target, points, active) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, mission.getTitle());
            statement.setString(2, mission.getDescription());
            statement.setString(3, mission.getCategory());
            statement.setInt(4, mission.getTarget());
            statement.setInt(5, mission.getPoints());
            statement.setBoolean(6, mission.isActive());
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) mission.setId(keys.getLong(1));
            }
            return mission;
        } catch (SQLException exception) {
            throw new IllegalStateException("Não foi possível criar a missão", exception);
        }
    }

    @Override
    public Optional<Mission> findById(Long id) {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM missions WHERE id=?")) {
            statement.setLong(1, id);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? Optional.of(map(result)) : Optional.empty();
            }
        } catch (SQLException exception) {
            throw new IllegalStateException("Não foi possível consultar a missão", exception);
        }
    }

    @Override
    public List<Mission> findAll() {
        List<Mission> missions = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM missions ORDER BY id");
             ResultSet result = statement.executeQuery()) {
            while (result.next()) missions.add(map(result));
            return missions;
        } catch (SQLException exception) {
            throw new IllegalStateException("Não foi possível listar as missões", exception);
        }
    }

    @Override
    public Mission update(Mission mission) {
        if (mission.getId() == null) throw new IllegalArgumentException("A missão precisa de ID para ser atualizada");
        String sql = "UPDATE missions SET title=?, description=?, category=?, target=?, points=?, active=? WHERE id=?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, mission.getTitle());
            statement.setString(2, mission.getDescription());
            statement.setString(3, mission.getCategory());
            statement.setInt(4, mission.getTarget());
            statement.setInt(5, mission.getPoints());
            statement.setBoolean(6, mission.isActive());
            statement.setLong(7, mission.getId());
            if (statement.executeUpdate() == 0) throw new IllegalArgumentException("Missão não encontrada");
            return mission;
        } catch (SQLException exception) {
            throw new IllegalStateException("Não foi possível atualizar a missão", exception);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement("DELETE FROM missions WHERE id=?")) {
            statement.setLong(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException exception) {
            throw new IllegalStateException("Não foi possível excluir a missão", exception);
        }
    }

    private Mission map(ResultSet result) throws SQLException {
        return new Mission(result.getLong("id"), result.getString("title"), result.getString("description"),
                result.getString("category"), result.getInt("target"), result.getInt("points"),
                result.getBoolean("active"));
    }
}
