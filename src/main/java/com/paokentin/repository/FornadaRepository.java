package com.paokentin.repository;

import com.paokentin.model.Fornada;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class FornadaRepository {

  private final DataSource dataSource;

  public FornadaRepository(DataSource dataSource) {
    this.dataSource = dataSource;
  }

  private Fornada mapRow(ResultSet rs) throws SQLException {
    Fornada f = new Fornada();
    f.setId(rs.getInt("id"));
    f.setPaoId(rs.getInt("pao_id"));
    f.setDataInicio(rs.getObject("data_inicio", LocalDateTime.class));
    return f;
  }

  public int criarFornada(int paoId) {
    String sql = "INSERT INTO fornada (pao_id) VALUES (?)";
    try (Connection conn = dataSource.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setInt(1, paoId);
      return ps.executeUpdate();
    } catch (SQLException e) {
      throw new RuntimeException("Erro ao inserir fornada", e);
    }
  }

  public Integer criarFornadaRetornandoId(int paoId) {
    String sql = "INSERT INTO fornada (pao_id) VALUES (?)";
    try (Connection conn = dataSource.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
      ps.setInt(1, paoId);
      ps.executeUpdate();
      try (ResultSet rs = ps.getGeneratedKeys()) {
        if (rs.next()) return rs.getInt(1);
        return null;
      }
    } catch (SQLException e) {
      throw new RuntimeException("Erro ao inserir fornada (com retorno de ID)", e);
    }
  }

  public List<Fornada> ultimasFornadasPorPao() {
    String sql = """
      SELECT f.id, f.pao_id, f.data_inicio
      FROM fornada f
      INNER JOIN (
        SELECT pao_id, MAX(data_inicio) AS max_data
        FROM fornada
        GROUP BY pao_id
      ) t ON t.pao_id = f.pao_id AND t.max_data = f.data_inicio
      ORDER BY f.pao_id
      """;
    List<Fornada> lista = new ArrayList<>();
    try (Connection conn = dataSource.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
      while (rs.next()) {
        lista.add(mapRow(rs));
      }
      return lista;
    } catch (SQLException e) {
      throw new RuntimeException("Erro ao buscar últimas fornadas por pão", e);
    }
  }

  public List<Fornada> findByPao(int paoId) {
    String sql = """
      SELECT id, pao_id, data_inicio
      FROM fornada
      WHERE pao_id = ?
      ORDER BY data_inicio DESC
      """;
    List<Fornada> lista = new ArrayList<>();
    try (Connection conn = dataSource.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setInt(1, paoId);
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          lista.add(mapRow(rs));
        }
      }
      return lista;
    } catch (SQLException e) {
      throw new RuntimeException("Erro ao buscar fornadas por pão", e);
    }
  }
}
