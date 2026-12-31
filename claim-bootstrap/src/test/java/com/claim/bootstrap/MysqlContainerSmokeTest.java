package com.claim.bootstrap;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIf;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Testcontainers(disabledWithoutDocker = true)
@EnabledIf("dockerAvailable")
class MysqlContainerSmokeTest {

    static boolean dockerAvailable() {
        try {
            Process process = new ProcessBuilder("docker", "info").start();
            return process.waitFor() == 0;
        } catch (Exception ex) {
            return false;
        }
    }

    @Test
    void mysql57AcceptsConnections() throws Exception {
        try (MySQLContainer<?> mysql = new MySQLContainer<>("mysql:5.7.34")
                .withDatabaseName("claim")
                .withUsername("claim")
                .withPassword("claim")) {
            mysql.start();
            try (Connection connection = DriverManager.getConnection(mysql.getJdbcUrl(), mysql.getUsername(), mysql.getPassword());
                 ResultSet rs = connection.createStatement().executeQuery("SELECT 1")) {
                assertTrue(rs.next());
            }
        }
    }
}
