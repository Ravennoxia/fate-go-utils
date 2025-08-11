package app.fate_go_utils.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;

@Repository
public class FateRepository {

  private final DataSource dataSource;

  @Autowired
  public FateRepository(DataSource dataSource) {
    this.dataSource = dataSource;
  }

  public String getTestMessage() {
    return "Test Message";
  }
}
