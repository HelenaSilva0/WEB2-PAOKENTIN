package com.paokentin.model;


public class Pao {
  private Integer id;
  private String nome;
  private String descricao;
  private Integer tempoPreparoMin;
  private String cor;

  // getters e setters
  public Integer getId() { return id; }
  public void setId(Integer id) { this.id = id; }
  public String getNome() { return nome; }
  public void setNome(String nome) { this.nome = nome; }
  public String getDescricao() { return descricao; }
  public void setDescricao(String descricao) { this.descricao = descricao; }
  public Integer getTempoPreparoMin() { return tempoPreparoMin; }
  public void setTempoPreparoMin(Integer tempoPreparoMin) { this.tempoPreparoMin = tempoPreparoMin; }
  public String getCor() { return cor; }
  public void setCor(String cor) { this.cor = cor; }
}