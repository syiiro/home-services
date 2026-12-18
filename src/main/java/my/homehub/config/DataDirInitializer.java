package my.homehub.config;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataDirInitializer {

    private static final String DB_URL = "jdbc:sqlite:./data/homeservice.db";

    public DataDirInitializer() {
        try {
            Path dataDir = Path.of("./data");
            Files.createDirectories(dataDir);
            configureSqlitePragmas();
        } catch (IOException | SQLException ex) {
            throw new IllegalStateException("Failed to initialize SQLite data directory or pragmas", ex);
        }
    }

    private void configureSqlitePragmas() throws SQLException {
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute("PRAGMA journal_mode=WAL;");
            stmt.execute("PRAGMA busy_timeout=5000;");
            stmt.execute("PRAGMA foreign_keys=ON;");
        }
    }
}