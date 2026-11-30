package br.edu.ifsuldeminas.pedro.dao;

import br.edu.ifsuldeminas.pedro.modelo.entidade.Fornecedor;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author 12986252621
 */
public class FornecedorDao extends GenericoDAO<Fornecedor> {

    public void salvar(Fornecedor objFornecedor) {
        String sql = "INSERT INTO fornecedores(nome, contato, cnpj, endereco) VALUES(?,?,?,?)";
        save(sql, objFornecedor.getNome(), objFornecedor.getContato(), 
             objFornecedor.getCnpj(), objFornecedor.getEndereco());
    }

    public void alterar(Fornecedor objFornecedor) {
        String sql = "UPDATE fornecedores SET nome=?, contato=?, cnpj=?, endereco=? WHERE idFornecedor=?";
        save(sql, objFornecedor.getNome(), objFornecedor.getContato(), 
             objFornecedor.getCnpj(), objFornecedor.getEndereco(), objFornecedor.getIdFornecedor());    
    }

    public void excluir(Fornecedor objFornecedor) {
        String sql = "DELETE FROM fornecedores WHERE idFornecedor=?";
        save(sql, objFornecedor.getIdFornecedor());
    }

    public List<Fornecedor> buscarTodosFornecedores() {
        String sql = "SELECT * FROM fornecedores";
        return buscarTodos(sql, new FornecedorRowMapper());
    }

    public Fornecedor buscarFornecedorPorId(int id) {
        String sql = "SELECT * FROM fornecedores WHERE idFornecedor=?";
        return buscarPorId(sql, new FornecedorRowMapper(), id);
    }

    private static class FornecedorRowMapper implements RowMapper<Fornecedor> {

        @Override
        public Fornecedor mapRow(ResultSet rs) throws SQLException {
            Fornecedor objFornecedor = new Fornecedor();

            objFornecedor.setIdFornecedor(rs.getInt("idFornecedor"));
            objFornecedor.setNome(rs.getString("nome"));
            objFornecedor.setContato(rs.getString("contato"));
            objFornecedor.setCnpj(rs.getString("cnpj"));
            objFornecedor.setEndereco(rs.getString("endereco"));

            return objFornecedor;
        }
    }
}