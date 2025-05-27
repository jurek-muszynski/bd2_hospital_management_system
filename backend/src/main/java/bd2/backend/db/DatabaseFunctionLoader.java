package bd2.backend.db;


import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Component
public class DatabaseFunctionLoader {

    private final JdbcTemplate jdbcTemplate;
    private final ResourceLoader resourceLoader;

    @Autowired
    public DatabaseFunctionLoader(JdbcTemplate jdbcTemplate, ResourceLoader resourceLoader) {
        this.jdbcTemplate = jdbcTemplate;
        this.resourceLoader = resourceLoader;
    }

    @PostConstruct
    public void loadFunctions() {
        try {
            // Załaduj plik z funkcją
            Resource resource = resourceLoader.getResource("classpath:db/functions/get_patient_appointments_by_month.sql");
            String sql = new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);

            // Wykonaj SQL na bazie
            jdbcTemplate.execute(sql);

            System.out.println("Database function get_patient_appointments_by_month loaded successfully.");
        } catch (IOException e) {
            throw new RuntimeException("Failed to load function SQL file", e);
        } catch (Exception e) {
            throw new RuntimeException("Failed to execute SQL function on DB", e);
        }
    }
}

