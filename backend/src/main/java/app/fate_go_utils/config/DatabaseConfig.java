package app.fate_go_utils.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

@Configuration
public class DatabaseConfig {

  private String readSecret(String filePath) throws IOException {
    return new String(Files.readAllBytes(Paths.get(filePath))).trim();
  }

  @Bean
  public DataSource dataSource() throws IOException {
    HikariConfig config = new HikariConfig();
    config.setJdbcUrl("jdbc:postgresql://db:5432/fate_go_db");
    config.setUsername(readSecret("/run/secrets/db_user"));
    config.setPassword(readSecret("/run/secrets/db_password"));
    config.setDriverClassName("org.postgresql.Driver");
    config.setMaximumPoolSize(10);
    config.setConnectionTimeout(30000);
    return new HikariDataSource(config);
  }
}
