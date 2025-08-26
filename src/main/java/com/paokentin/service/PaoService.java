package com.paokentin.service;

import com.paokentin.model.Pao;
import com.paokentin.repository.PaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaoService {
  private final PaoRepository repo;
  public PaoService(PaoRepository repo) { this.repo = repo; }

  public List<Pao> listar() { return repo.findAll(); }
  public Pao buscar(int id) { return repo.findById(id).orElseThrow(); }
  public void criar(Pao p) { repo.insert(p); }
}
