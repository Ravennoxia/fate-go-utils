package app.fate_go_utils.service;

import app.fate_go_utils.repository.FateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FateService {

  private final FateRepository repository;

  @Autowired
  public FateService(FateRepository repository) {
    this.repository = repository;
  }

  public String getMessage() {
    return repository.getTestMessage();
  }
}
