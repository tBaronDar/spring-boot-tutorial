package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

@RestController
public class MyRestController {
  @Value("${player.name}")
  private String playerName;

  @Value("${gang.nickname}")
  private String gangNickname;

  @GetMapping("/")
  public String sayHi() {
    return "Coucou!" + playerName + gangNickname;
  }

  @GetMapping("/test")
  public String testFcn() {
    return "Coucou!";
  }
}
