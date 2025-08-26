package com.paokentin.repository;

import com.paokentin.model.Pao;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class PaoRepository {

  private final DataSource dataSource;

  public PaoRepository(DataSource dataSource) {
    this.dataSource = dataSource;
  }

  private Pao mapRow(ResultSet rs) throws SQLException {
    Pao p = new Pao();
    p.setId(rs.getInt("id"));
    p.setNome(rs.getString("nome"));
    p.setDescricao(rs.getString("descricao"));
    p.setTempoPreparoMin(rs.getInt("tempo_preparo_min"));
    p.setCor(rs.getString("cor"));
    return p;
  }

  public List<Pao> findAll() {
    String sql = "SELECT id, nome, descricao, tempo_preparo_min, cor FROM pao ORDER BY nome";
    List<Pao> lista = new ArrayList<>();
    try (Connection conn = dataSource.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

      while (rs.next()) {
        lista.add(mapRow(rs));
      }
      return lista;

    } catch (SQLException e) {
      throw new RuntimeException("Erro ao listar pães", e);
    }
  }

  public Optional<Pao> findById(int id) {
    String sql = "SELECT id, nome, descricao, tempo_preparo_min, cor FROM pao WHERE id = ?";
    try (Connection conn = dataSource.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

      ps.setInt(1, id);
      try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) {
          return Optional.of(mapRow(rs));
        }
        return Optional.empty();
      }

    } catch (SQLException e) {
      throw new RuntimeException("Erro ao buscar pão por id " + id, e);
    }
  }

  public int insert(Pao p) {
    String sql = """
        INSERT INTO pao (nome, descricao, tempo_preparo_min, cor)
        VALUES (?, ?, ?, ?)
        """;
    try (Connection conn = dataSource.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

      ps.setString(1, p.getNome());
      ps.setString(2, p.getDescricao());
      ps.setInt(3, p.getTempoPreparoMin());
      ps.setString(4, p.getCor());
      return ps.executeUpdate();

    } catch (SQLException e) {
      throw new RuntimeException("Erro ao inserir pão", e);
    }
  }

  public Integer insertReturningId(Pao p) {
    String sql = """
        INSERT INTO pao (nome, descricao, tempo_preparo_min, cor)
        VALUES (?, ?, ?, ?)
        """;
    try (Connection conn = dataSource.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

      ps.setString(1, p.getNome());
      ps.setString(2, p.getDescricao());
      ps.setInt(3, p.getTempoPreparoMin());
      ps.setString(4, p.getCor());
      ps.executeUpdate();

      try (ResultSet keys = ps.getGeneratedKeys()) {
        if (keys.next()) return keys.getInt(1);
        return null;
      }

    } catch (SQLException e) {
      throw new RuntimeException("Erro ao inserir pão (retornando ID)", e);
    }
  }

  public int update(Pao p) {
    String sql = """
        UPDATE pao
           SET nome = ?, descricao = ?, tempo_preparo_min = ?, cor = ?
         WHERE id = ?
        """;
    try (Connection conn = dataSource.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

      ps.setString(1, p.getNome());
      ps.setString(2, p.getDescricao());
      ps.setInt(3, p.getTempoPreparoMin());
      ps.setString(4, p.getCor());
      ps.setInt(5, p.getId());
      return ps.executeUpdate();

    } catch (SQLException e) {
      throw new RuntimeException("Erro ao atualizar pão id=" + p.getId(), e);
    }
  }

  public int delete(int id) {
    String sql = "DELETE FROM pao WHERE id = ?";
    try (Connection conn = dataSource.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

      ps.setInt(1, id);
      return ps.executeUpdate();

    } catch (SQLException e) {
      throw new RuntimeException("Erro ao remover pão id=" + id, e);
    }
  }
}
