/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.pedro.dao;

import br.edu.ifsuldeminas.pedro.modelo.entidade.Mesa;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
/**
 *
 * @author 12986252621
 */
public class MesaDao extends GenericoDAO<Mesa> {

    public void salvar(Mesa objMesa) {
        String sql = "INSERT INTO mesa(NUMERO, CAPACIDADE) VALUES(?,?)";
        save(sql, objMesa.getNumero(), objMesa.getCapacidade());
    }

    public void alterar(Mesa objMesa) {
        String sql = "UPDATE masa SET NUMERO=?, CAPACIDADE=?, DATANASCIMENTO=?, ENDERECO=?, EMAIL=? WHERE idMesa=?";
        save(sql, objMesa.getNumero(), objMesa.getCapacidade());    
    }

    public void excluir(Mesa objMesa) {
        String sql = "DELETE FROM mesa WHERE idMesa=?";
        save(sql, objMesa.getIdMesa());
    }

    public List<Mesa> buscarTodosMesas() {
        String sql = "SELECT * FROM mesa";
        return buscarTodos(sql, new MesaRowMapper());
    }

    public Mesa buscarMesaPorId(int id) {
        String sql = "SELECT * FROM mesa WHERE idMesa=?";
        return buscarPorId(sql, new MesaRowMapper(), id);
    }

    private static class MesaRowMapper implements RowMapper<Mesa> {

        @Override
        public Mesa mapRow(ResultSet rs) throws SQLException {
            Mesa objMesa = new Mesa();

            objMesa.setIdMesa(rs.getInt("idMesa"));
            objMesa.setNumero(rs.getDouble("NUMERO"));
            objMesa.setCapacidade(rs.getDouble("CAPACIDADE"));

            System.out.println("Mapeando o objeto: " + objMesa.toString());

            return objMesa;
        }
    }
}