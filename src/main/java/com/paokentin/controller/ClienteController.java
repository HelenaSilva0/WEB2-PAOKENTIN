package com.paokentin.controller;

import com.paokentin.service.FornadaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ClienteController {
  private final FornadaService service;
  public ClienteController(FornadaService s){ this.service=s; }

  @GetMapping({"/", "/cliente"})
  public String home(Model model) {
    model.addAttribute("status", service.statusUltimasFornadas());
    return "cliente/index";
  }
}

