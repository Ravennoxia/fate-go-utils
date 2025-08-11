package app.fate_go_utils.controller;

import app.fate_go_utils.service.FateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class FateController {
  private final FateService fateService;

  @Autowired
  public FateController(FateService fateService) {
    this.fateService = fateService;
  }

  @GetMapping("/test")
  public String getTest() {
    return fateService.getMessage();
  }
}
