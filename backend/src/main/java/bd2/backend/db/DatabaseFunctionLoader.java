package bd2.backend.db;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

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
        List<String> functionFiles = List.of(
                "classpath:db/functions/get_patient_appointments_by_month.sql",
                "classpath:db/functions/get_available_shifts_for_doctor.sql"
        );

        for (String path : functionFiles) {
            try {
                Resource resource = resourceLoader.getResource(path);
                String sql = new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);

                jdbcTemplate.execute(sql);

                String functionName = path.substring(path.lastIndexOf("/") + 1);
                System.out.printf("✓ Loaded database function: %s%n", functionName);
            } catch (IOException e) {
                throw new RuntimeException("❌ Failed to read SQL file: " + path, e);
            } catch (Exception e) {
                throw new RuntimeException("❌ Failed to execute SQL for file: " + path, e);
            }
        }
    }
}
