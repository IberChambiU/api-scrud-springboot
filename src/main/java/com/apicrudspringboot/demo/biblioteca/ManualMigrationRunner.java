package com.apicrudspringboot.demo.biblioteca;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.sql.DataSource;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Small manual migrator: if the table `libros` doesn't exist, execute the
 * SQL file `db/migration/V1__create_libros_table.sql` found on the classpath.
 * This avoids relying on Flyway when the server version isn't recognized.
 */
@Component
public class ManualMigrationRunner implements CommandLineRunner {

    private final DataSource dataSource;

    public ManualMigrationRunner(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void run(String... args) throws Exception {
        try (Connection c = dataSource.getConnection();
             Statement s = c.createStatement()) {

            // Check whether table 'libros' exists
            boolean exists = false;
            ResultSet rs = c.getMetaData().getTables(null, null, "libros", null);
            if (rs != null && rs.next()) {
                exists = true;
                rs.close();
            }

            if (!exists) {
                // read migration file from classpath
                try (InputStream in = getClass().getClassLoader().getResourceAsStream("db/migration/V1__create_libros_table.sql")) {
                    if (in != null) {
                        String sql = new String(in.readAllBytes(), StandardCharsets.UTF_8);
                        // split on semicolon to execute statements (simple)
                        String[] statements = sql.split(";\\s*\r?\n");
                        for (String st : statements) {
                            String t = st.trim();
                            if (!t.isEmpty()) {
                                s.execute(t);
                            }
                        }
                    }
                }
            }
        }
    }
}
