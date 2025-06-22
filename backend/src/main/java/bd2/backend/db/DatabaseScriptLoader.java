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
public class DatabaseScriptLoader {

    private final JdbcTemplate jdbcTemplate;
    private final ResourceLoader resourceLoader;

    @Autowired
    public DatabaseScriptLoader(JdbcTemplate jdbcTemplate, ResourceLoader resourceLoader) {
        this.jdbcTemplate = jdbcTemplate;
        this.resourceLoader = resourceLoader;
    }

    @PostConstruct
    public void loadScripts() {
        List<String> scriptFiles = List.of(
                "classpath:db/functions/get_patient_appointments_by_month.sql",
                "classpath:db/functions/get_available_shifts_for_doctor.sql",
                "classpath:db/triggers/check_shift_time_before_appointment_insert.sql",
                "classpath:db/triggers/check_shift_time_before_scheduled_procedure_insert.sql",
                "classpath:db/triggers/create_medical_history_after_patient_insert.sql",
                // "classpath:db/triggers/append_billing_after_patient_service.sql",
                "classpath:db/functions/report_doctor_activities.sql",
                "classpath:db/functions/report_doctor_profit.sql",
                "classpath:db/functions/report_patient_billing.sql",
                "classpath:db/functions/report_patient_services.sql"  // ,
                // "classpath:db/test-data/doctor_profit_test_data.sql"
        );

        for (String path : scriptFiles) {
            try {
                Resource resource = resourceLoader.getResource(path);
                String sql = new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);

                jdbcTemplate.execute(sql);

                String scriptName = path.substring(path.lastIndexOf("/") + 1);
                System.out.printf("✓ Loaded database script: %s%n", scriptName);
            } catch (IOException e) {
                throw new RuntimeException("❌ Failed to read SQL file: " + path, e);
            } catch (Exception e) {
                throw new RuntimeException("❌ Failed to execute SQL for file: " + path, e);
            }
        }
    }
}
