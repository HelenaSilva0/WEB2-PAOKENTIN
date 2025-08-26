package com.paokentin.service;

import com.paokentin.model.Fornada;
import com.paokentin.model.Pao;
import com.paokentin.repository.FornadaRepository;
import com.paokentin.repository.PaoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;

@Service
public class FornadaService {
  private final FornadaRepository fornadaRepo;
  private final PaoRepository paoRepo;

  public FornadaService(FornadaRepository f, PaoRepository p) {
    this.fornadaRepo = f; this.paoRepo = p;
  }

  public void registrarFornada(int paoId) {
    fornadaRepo.criarFornada(paoId);
  }

  public List<Map<String, Object>> statusUltimasFornadas() {
    var ultimas = fornadaRepo.ultimasFornadasPorPao();
    var paes = paoRepo.findAll();

    Map<Integer, Pao> porId = new HashMap<>();
    for (var p : paes) porId.put(p.getId(), p);

    List<Map<String, Object>> out = new ArrayList<>();
    for (var f : ultimas) {
      var p = porId.get(f.getPaoId());
      if (p == null) continue;

      LocalDateTime prontoEm = f.getDataInicio().plusMinutes(p.getTempoPreparoMin());
      boolean pronto = LocalDateTime.now(ZoneId.of("America/Recife")).isAfter(prontoEm);

      Map<String, Object> linha = new HashMap<>();
      linha.put("pao", p);
      linha.put("fornada", f);
      linha.put("prontoEm", prontoEm);
      linha.put("pronto", pronto);
      out.add(linha);
    }
    return out;
  }
}
