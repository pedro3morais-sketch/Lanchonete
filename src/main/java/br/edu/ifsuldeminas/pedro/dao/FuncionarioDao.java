/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.pedro.dao;

import br.edu.ifsuldeminas.pedro.modelo.entidade.Funcionario;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
/**
 *
 * @author 12986252621
 */
public class FuncionarioDao extends GenericoDAO<Funcionario> {

    public void salvar(Funcionario objFuncionario) {
        String sql = "INSERT INTO funcionario(NOME, CARGO, SALARIO) VALUES(?,?,?)";
        save(sql, objFuncionario.getNome(), objFuncionario.getCargo(), objFuncionario.getSalario());
    }

    public void alterar(Funcionario objFuncionario) {
        String sql = "UPDATE funcionario SET NOME=?, CARGO=?, SALARIO=?, DATANASCIMENTO=?, ENDERECO=?, EMAIL=? WHERE idFuncionario=?";
        save(sql, objFuncionario.getNome(), objFuncionario.getCargo(), objFuncionario.getSalario());    
    }

    public void excluir(Funcionario objFuncionario) {
        String sql = "DELETE FROM funcionario WHERE idFuncionario=?";
        save(sql, objFuncionario.getIdFuncionario());
    }

    public List<Funcionario> buscarTodosFuncionarios() {
        String sql = "SELECT * FROM funcionario";
        return buscarTodos(sql, new FuncionarioRowMapper());
    }

    public Funcionario buscarFuncionarioPorId(int id) {
        String sql = "SELECT * FROM funcionario WHERE idFuncionario=?";
        return buscarPorId(sql, new FuncionarioRowMapper(), id);
    }

    private static class FuncionarioRowMapper implements RowMapper<Funcionario> {

        @Override
        public Funcionario mapRow(ResultSet rs) throws SQLException {
            Funcionario objFuncionario = new Funcionario();

            objFuncionario.setIdFuncionario(rs.getInt("idFuncionario"));
            objFuncionario.setNome(rs.getString("NOME"));
            objFuncionario.setCargo(rs.getString("CARGO"));
            objFuncionario.setSalario(rs.getDouble("SALARIO"));

            System.out.println("Mapeando o objeto: " + objFuncionario.toString());

            return objFuncionario;
        }
    }
}