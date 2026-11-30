package br.edu.ifsuldeminas.pedro.dao;

import br.edu.ifsuldeminas.pedro.modelo.entidade.Compra;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class CompraDao extends GenericoDAO<Compra> {

    public void salvar(Compra objCompra) {
        String sql = "INSERT INTO Compra(dataCompra, idFornecedor, idFuncionario) VALUES(?,?,?)";
        save(sql, objCompra.getDataCompra(), objCompra.getFornecedor().getIdFornecedor(), objCompra.getFuncionario().getIdFuncionario());
    }

    public int buscarUltimoId() {
        String sql = "SELECT * FROM Compra ORDER BY idCompra DESC LIMIT 1";
        List<Compra> lista = buscarTodos(sql, new CompraRowMapper());
        if (lista != null && !lista.isEmpty()) {
            return lista.get(0).getIdCompra();
        }
        return 0;
    }

    public void alterar(Compra objCompra) {
        String sql = "UPDATE Compra SET dataCompra=?, idFornecedor=?, idFuncionario=? WHERE idCompra=?";
        save(sql, objCompra.getDataCompra(), objCompra.getFornecedor().getIdFornecedor(), objCompra.getFuncionario().getIdFuncionario(), objCompra.getIdCompra());
    }

    public void excluir(Compra objCompra) {
        String sql = "DELETE FROM Compra WHERE idCompra=?";
        save(sql, objCompra.getIdCompra());
    }

    public List<Compra> buscarTodosCompras() {
        String sql = "SELECT * FROM Compra";
        return buscarTodos(sql, new CompraRowMapper());
    }

    public Compra buscarCompraPorId(int id) {
        String sql = "SELECT * FROM Compra WHERE idCompra=?";
        return buscarPorId(sql, new CompraRowMapper(), id);
    }

    private static class CompraRowMapper implements RowMapper<Compra> {
        FornecedorDao fornecedorDao = new FornecedorDao();
        FuncionarioDao funcionarioDao = new FuncionarioDao();

        @Override
        public Compra mapRow(ResultSet rs) throws SQLException {
            Compra objCompra = new Compra();
            objCompra.setIdCompra(rs.getInt("idCompra"));
            objCompra.setDataCompra(rs.getString("dataCompra"));
            objCompra.setFornecedor(fornecedorDao.buscarFornecedorPorId(rs.getInt("idFornecedor")));
            objCompra.setFuncionario(funcionarioDao.buscarFuncionarioPorId(rs.getInt("idFuncionario")));
            return objCompra;
        }
    }
}