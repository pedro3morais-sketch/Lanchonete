/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.pedro.dao;

import br.edu.ifsuldeminas.pedro.modelo.entidade.Categoria;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author 12986252621
 */
public class CategoriaDao extends GenericoDAO<Categoria> {

    public void salvar(Categoria objCategoria) {
        String sql = "INSERT INTO categoria(NOME) VALUES(?)";
        save(sql, objCategoria.getNome());
    }

    public void alterar(Categoria objCategoria) {
        String sql = "UPDATE categoria SET NOME=? WHERE idCategoria=?";
        save(sql, objCategoria.getNome(), objCategoria.getIdCategoria());    
    }

    public void excluir(Categoria objCategoria) {
        String sql = "DELETE FROM categoria WHERE idCategoria=?";
        save(sql, objCategoria.getIdCategoria());
    }

    public List<Categoria> buscarTodasCategorias() {
        String sql = "SELECT * FROM categoria";
        return buscarTodos(sql, new CategoriaRowMapper());
    }

    public Categoria buscarCategoriaPorId(int id) {
        String sql = "SELECT * FROM categoria WHERE idCategoria=?";
        return buscarPorId(sql, new CategoriaRowMapper(), id);
    }

    private static class CategoriaRowMapper implements RowMapper<Categoria> {

        @Override
        public Categoria mapRow(ResultSet rs) throws SQLException {
            Categoria objCategoria = new Categoria();

            objCategoria.setIdCategoria(rs.getInt("idCategoria"));
            objCategoria.setNome(rs.getString("NOME"));


            return objCategoria;
        }
    }
}