/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.pedro.dao;

import br.edu.ifsuldeminas.pedro.modelo.entidade.Cliente;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
/**
 *
 * @author 12986252621
 */
public class ClienteDao extends GenericoDAO<Cliente> {

    public void salvar(Cliente objCliente) {
        String sql = "INSERT INTO cliente (nome, telefone, cpf, dataNascimento, endereco, email) VALUES(?,?,?,?,?,?)";
        save(sql, objCliente.getNome(), objCliente.getTelefone(), objCliente.getCpf(), 
             objCliente.getDataNascimento(), objCliente.getEndereco(), objCliente.getEmail());
    }

    public void alterar(Cliente objCliente) {
        String sql = "UPDATE cliente SET nome=?, telefone=?, cpf=?, dataNascimento=?, endereco=?, email=? WHERE idCliente=?";
        save(sql, objCliente.getNome(), objCliente.getTelefone(), objCliente.getCpf(), 
             objCliente.getDataNascimento(), objCliente.getEndereco(), objCliente.getEmail(), objCliente.getIdCliente());    
    }

    public void excluir(Cliente objCliente) {
        String sql = "DELETE FROM cliente WHERE idCliente=?";
        save(sql, objCliente.getIdCliente());
    }

    public List<Cliente> buscarTodosClientes() {
        String sql = "SELECT * FROM cliente";
        return buscarTodos(sql, new ClienteRowMapper());
    }

    public Cliente buscarClientePorId(int id) {
        String sql = "SELECT * FROM cliente WHERE idCliente=?";
        return buscarPorId(sql, new ClienteRowMapper(), id);
    }

    private static class ClienteRowMapper implements RowMapper<Cliente> {

        @Override
        public Cliente mapRow(ResultSet rs) throws SQLException {
            Cliente objCliente = new Cliente();

            objCliente.setIdCliente(rs.getInt("idCliente"));
            objCliente.setNome(rs.getString("nome"));
            objCliente.setTelefone(rs.getString("telefone"));
            objCliente.setCpf(rs.getString("cpf"));
            objCliente.setDataNascimento(rs.getString("dataNascimento"));
            objCliente.setEndereco(rs.getString("endereco"));
            objCliente.setEmail(rs.getString("email"));

            System.out.println("Mapeando o objeto: " + objCliente.toString());

            return objCliente;
        }
    }
}