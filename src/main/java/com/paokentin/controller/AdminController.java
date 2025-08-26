package com.paokentin.controller;

import com.paokentin.model.Pao;
import com.paokentin.service.PaoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/paes")
public class AdminController {
  private final PaoService service;
  public AdminController(PaoService s){ this.service=s; }

  @GetMapping
  public String listar(Model model) {
    model.addAttribute("paes", service.listar());
    return "admin/paoList";
  }

  @GetMapping("/novo")
  public String form(Model model) {
    model.addAttribute("pao", new Pao());
    return "admin/paoForm";
  }

  @PostMapping
  public String criar(@ModelAttribute Pao pao) {
    service.criar(pao);
    return "redirect:/admin/paes";
  }

  @GetMapping("/{id}")
  public String detalhe(@PathVariable int id, Model model) {
    model.addAttribute("p", service.buscar(id));
    return "admin/paoDetail";
  }
}