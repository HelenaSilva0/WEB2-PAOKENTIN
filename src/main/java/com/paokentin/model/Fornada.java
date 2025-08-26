package com.paokentin.model;

import java.time.LocalDateTime;

public class Fornada {
  private Integer id;
  private Integer paoId;
  private LocalDateTime dataInicio;

  public Integer getId() { return id; }
  public void setId(Integer id) { this.id = id; }
  public Integer getPaoId() { return paoId; }
  public void setPaoId(Integer paoId) { this.paoId = paoId; }
  public LocalDateTime getDataInicio() { return dataInicio; }
  public void setDataInicio(LocalDateTime dataInicio) { this.dataInicio = dataInicio; }
}