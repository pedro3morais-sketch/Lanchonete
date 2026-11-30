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
        String sql = "INSERT INTO CLIENTE(NOME, TELEFONE, CPF, DATANASCIMENTO, ENDERECO, EMAIL) VALUES(?,?,?,?,?,?)";
        save(sql, objCliente.getNome(), objCliente.getTelefone(), objCliente.getCpf(), 
             objCliente.getDataNascimento(), objCliente.getEndereco(), objCliente.getEmail());
    }

    public void alterar(Cliente objCliente) {
        String sql = "UPDATE CLIENTE SET NOME=?, TELEFONE=?, CPF=?, DATANASCIMENTO=?, ENDERECO=?, EMAIL=? WHERE IDCLIENTE=?";
        save(sql, objCliente.getNome(), objCliente.getTelefone(), objCliente.getCpf(), 
             objCliente.getDataNascimento(), objCliente.getEndereco(), objCliente.getEmail(), objCliente.getIdCliente());    
    }

    public void excluir(Cliente objCliente) {
        String sql = "DELETE FROM CLIENTE WHERE IDCLIENTE=?";
        save(sql, objCliente.getIdCliente());
    }

    public List<Cliente> buscarTodosClientes() {
        String sql = "SELECT * FROM CLIENTE";
        return buscarTodos(sql, new ClienteRowMapper());
    }

    public Cliente buscarClientePorId(int id) {
        String sql = "SELECT * FROM CLIENTE WHERE IDCLIENTE=?";
        return buscarPorId(sql, new ClienteRowMapper(), id);
    }

    private static class ClienteRowMapper implements RowMapper<Cliente> {

        @Override
        public Cliente mapRow(ResultSet rs) throws SQLException {
            Cliente objCliente = new Cliente();

            objCliente.setIdCliente(rs.getInt("IDCLIENTE"));
            objCliente.setNome(rs.getString("NOME"));
            objCliente.setTelefone(rs.getString("TELEFONE"));
            objCliente.setCpf(rs.getString("CPF"));
            objCliente.setDataNascimento(rs.getString("DATANASCIMENTO"));
            objCliente.setEndereco(rs.getString("ENDERECO"));
            objCliente.setEmail(rs.getString("EMAIL"));

            System.out.println("Mapeando o objeto: " + objCliente.toString());

            return objCliente;
        }
    }
}