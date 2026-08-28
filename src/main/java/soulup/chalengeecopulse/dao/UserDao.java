package soulup.chalengeecopulse.dao;

import soulup.chalengeecopulse.connection.DatabaseConnection;
import soulup.chalengeecopulse.model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserDao implements CrudDao<User> {
    @Override
    public User create(User user) {
        String sql = "INSERT INTO users (external_id, username, email, points, current_streak, created_at) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, user.getExternalId());
            statement.setString(2, user.getUsername());
            statement.setString(3, user.getEmail());
            statement.setInt(4, user.getPoints());
            statement.setInt(5, user.getCurrentStreak());
            statement.setTimestamp(6, Timestamp.valueOf(user.getCreatedAt()));
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) user.setId(keys.getLong(1));
            }
            return user;
        } catch (SQLException exception) {
            throw new IllegalStateException("Não foi possível criar o usuário", exception);
        }
    }

    @Override
    public Optional<User> findById(Long id) {
        String sql = "SELECT * FROM users WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? Optional.of(map(result)) : Optional.empty();
            }
        } catch (SQLException exception) {
            throw new IllegalStateException("Não foi possível consultar o usuário", exception);
        }
    }

    @Override
    public List<User> findAll() {
        List<User> users = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM users ORDER BY id");
             ResultSet result = statement.executeQuery()) {
            while (result.next()) users.add(map(result));
            return users;
        } catch (SQLException exception) {
            throw new IllegalStateException("Não foi possível listar os usuários", exception);
        }
    }

    @Override
    public User update(User user) {
        if (user.getId() == null) throw new IllegalArgumentException("O usuário precisa de ID para ser atualizado");
        String sql = "UPDATE users SET external_id=?, username=?, email=?, points=?, current_streak=? WHERE id=?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, user.getExternalId());
            statement.setString(2, user.getUsername());
            statement.setString(3, user.getEmail());
            statement.setInt(4, user.getPoints());
            statement.setInt(5, user.getCurrentStreak());
            statement.setLong(6, user.getId());
            if (statement.executeUpdate() == 0) throw new IllegalArgumentException("Usuário não encontrado");
            return user;
        } catch (SQLException exception) {
            throw new IllegalStateException("Não foi possível atualizar o usuário", exception);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement("DELETE FROM users WHERE id=?")) {
            statement.setLong(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException exception) {
            throw new IllegalStateException("Não foi possível excluir o usuário", exception);
        }
    }

    private User map(ResultSet result) throws SQLException {
        return new User(result.getLong("id"), result.getString("external_id"), result.getString("username"),
                result.getString("email"), result.getInt("points"), result.getInt("current_streak"),
                result.getTimestamp("created_at").toLocalDateTime());
    }
}
