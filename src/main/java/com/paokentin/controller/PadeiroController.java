package com.paokentin.controller;

import com.paokentin.service.FornadaService;
import com.paokentin.service.PaoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/padeiro")
public class PadeiroController {
  private final PaoService paoService;
  private final FornadaService fornadaService;

  public PadeiroController(PaoService p, FornadaService f){
    this.paoService=p; this.fornadaService=f;
  }

  @GetMapping
  public String tela(Model model) {
    model.addAttribute("paes", paoService.listar());
    return "padeiro/fornadas";
  }

  @PostMapping("/fornadas")
  public String registrar(@RequestParam("paoId") int paoId) {
    fornadaService.registrarFornada(paoId);
    return "redirect:/padeiro";
  }
}
