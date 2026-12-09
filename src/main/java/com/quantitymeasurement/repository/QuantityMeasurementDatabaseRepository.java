package com.quantitymeasurement.repository;

import com.quantitymeasurement.entity.QuantityMeasurementEntity;
import com.quantitymeasurement.exception.QuantityMeasurementPersistenceException;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * JDBC-backed repository for persisting and querying quantity measurement history.
 */
public class QuantityMeasurementDatabaseRepository
        implements QuantityMeasurementRepository {

    private static final String INSERT_SQL = """
            INSERT INTO quantity_measurements
            (id, operation, operand1_value, first_unit,
             operand2_value, second_unit, result_value,
             result_unit, created_at)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

    private static final String SELECT_ALL_SQL = """
            SELECT id, operation, operand1_value, first_unit,
                   operand2_value, second_unit, result_value,
                   result_unit, created_at
            FROM quantity_measurements
            ORDER BY created_at DESC
            """;

    private static final String SELECT_BY_ID_SQL = """
            SELECT id, operation, operand1_value, first_unit,
                   operand2_value, second_unit, result_value,
                   result_unit, created_at
            FROM quantity_measurements
            WHERE id = ?
            """;

    private static final String SELECT_BY_OPERATION_SQL = """
            SELECT id, operation, operand1_value, first_unit,
                   operand2_value, second_unit, result_value,
                   result_unit, created_at
            FROM quantity_measurements
            WHERE UPPER(operation) = UPPER(?)
            ORDER BY created_at DESC
            """;

    private static final String COUNT_SQL = """
            SELECT COUNT(*) FROM quantity_measurements
            """;

    private static final String DELETE_BY_ID_SQL = """
            DELETE FROM quantity_measurements WHERE id = ?
            """;

    private static final String DELETE_ALL_SQL = """
            DELETE FROM quantity_measurements
            """;

    private final DataSource dataSource;

    public QuantityMeasurementDatabaseRepository(DataSource dataSource) {
        if (dataSource == null) {
            throw new IllegalArgumentException("DataSource cannot be null");
        }
        this.dataSource = dataSource;
    }

    @Override
    public QuantityMeasurementEntity save(
            QuantityMeasurementEntity measurement) {

        if (measurement == null) {
            throw new QuantityMeasurementPersistenceException(
                    "Measurement entity cannot be null");
        }

        try (Connection connection = dataSource.getConnection()) {
            return executeInTransaction(connection, () -> {
                try (PreparedStatement statement =
                             connection.prepareStatement(INSERT_SQL)) {
                    statement.setString(1, measurement.getId());
                    statement.setString(2, measurement.getOperation());
                    statement.setDouble(3, measurement.getFirstValue());
                    statement.setString(4, measurement.getFirstUnit());
                    statement.setDouble(5, measurement.getSecondValue());
                    statement.setString(6, measurement.getSecondUnit());
                    statement.setDouble(7, measurement.getResultValue());
                    statement.setString(8, measurement.getResultUnit());
                    statement.setTimestamp(
                            9, Timestamp.valueOf(measurement.getCreatedAt()));
                    statement.executeUpdate();
                    return measurement;
                }
            });
        } catch (SQLException exception) {
            throw new QuantityMeasurementPersistenceException(
                    "Failed to save quantity measurement", exception);
        }
    }

    @Override
    public List<QuantityMeasurementEntity> findAll() {
        List<QuantityMeasurementEntity> measurements = new ArrayList<>();

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(SELECT_ALL_SQL);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                measurements.add(mapRow(resultSet));
            }
            return measurements;

        } catch (SQLException exception) {
            throw new QuantityMeasurementPersistenceException(
                    "Failed to retrieve quantity measurements", exception);
        }
    }

    @Override
    public Optional<QuantityMeasurementEntity> findById(String id) {
        if (id == null) {
            return Optional.empty();
        }

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(SELECT_BY_ID_SQL)) {

            statement.setString(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapRow(resultSet));
                }
                return Optional.empty();
            }

        } catch (SQLException exception) {
            throw new QuantityMeasurementPersistenceException(
                    "Failed to find quantity measurement", exception);
        }
    }

    @Override
    public List<QuantityMeasurementEntity> findByOperation(String operation) {
        if (operation == null) {
            return List.of();
        }

        List<QuantityMeasurementEntity> measurements = new ArrayList<>();

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(SELECT_BY_OPERATION_SQL)) {

            statement.setString(1, operation);

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    measurements.add(mapRow(resultSet));
                }
            }
            return measurements;

        } catch (SQLException exception) {
            throw new QuantityMeasurementPersistenceException(
                    "Failed to find quantity measurements by operation",
                    exception);
        }
    }

    @Override
    public long count() {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(COUNT_SQL);
             ResultSet resultSet = statement.executeQuery()) {

            if (resultSet.next()) {
                return resultSet.getLong(1);
            }
            return 0L;

        } catch (SQLException exception) {
            throw new QuantityMeasurementPersistenceException(
                    "Failed to count quantity measurements", exception);
        }
    }

    @Override
    public void deleteById(String id) {
        if (id == null) {
            return;
        }

        try (Connection connection = dataSource.getConnection()) {
            executeInTransaction(connection, () -> {
                try (PreparedStatement statement =
                             connection.prepareStatement(DELETE_BY_ID_SQL)) {
                    statement.setString(1, id);
                    statement.executeUpdate();
                    return null;
                }
            });
        } catch (SQLException exception) {
            throw new QuantityMeasurementPersistenceException(
                    "Failed to delete quantity measurement", exception);
        }
    }

    @Override
    public void deleteAll() {
        try (Connection connection = dataSource.getConnection()) {
            executeInTransaction(connection, () -> {
                try (PreparedStatement statement =
                             connection.prepareStatement(DELETE_ALL_SQL)) {
                    statement.executeUpdate();
                    return null;
                }
            });
        } catch (SQLException exception) {
            throw new QuantityMeasurementPersistenceException(
                    "Failed to clear quantity measurements", exception);
        }
    }

    private <T> T executeInTransaction(
            Connection connection,
            SqlWork<T> work) throws SQLException {

        boolean previousAutoCommit = connection.getAutoCommit();
        connection.setAutoCommit(false);
        try {
            T result = work.execute();
            connection.commit();
            return result;
        } catch (SQLException | RuntimeException exception) {
            try {
                connection.rollback();
            } catch (SQLException rollbackException) {
                exception.addSuppressed(rollbackException);
            }
            throw exception;
        } finally {
            connection.setAutoCommit(previousAutoCommit);
        }
    }

    private QuantityMeasurementEntity mapRow(ResultSet resultSet)
            throws SQLException {

        return new QuantityMeasurementEntity(
                resultSet.getString("id"),
                resultSet.getString("operation"),
                resultSet.getDouble("operand1_value"),
                resultSet.getString("first_unit"),
                resultSet.getDouble("operand2_value"),
                resultSet.getString("second_unit"),
                resultSet.getDouble("result_value"),
                resultSet.getString("result_unit"),
                resultSet.getTimestamp("created_at").toLocalDateTime()
        );
    }

    @FunctionalInterface
    private interface SqlWork<T> {
        T execute() throws SQLException;
    }
}
