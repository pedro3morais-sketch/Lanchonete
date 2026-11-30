package br.edu.ifsuldeminas.pedro.dao;

import br.edu.ifsuldeminas.pedro.modelo.entidade.ItensCompra;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ItensCompraDao extends GenericoDAO<ItensCompra> {
    
    public void salvar(ItensCompra objItensCompra) {
        String sql = "INSERT INTO itenscompra(idCompra, idProduto, preco, quantidade) VALUES(?,?,?,?)";
        save(sql, 
             objItensCompra.getCompra().getIdCompra(), 
             objItensCompra.getProduto().getIdProduto(), 
             objItensCompra.getPreco(), 
             objItensCompra.getQuantidade());
    }

    public void alterar(ItensCompra objItensCompra) {
        String sql = "UPDATE itenscompra SET idCompra=?, idProduto=?, preco=?, quantidade=? WHERE idItensCompra=?";
        save(sql, 
             objItensCompra.getCompra().getIdCompra(), 
             objItensCompra.getProduto().getIdProduto(), 
             objItensCompra.getPreco(), 
             objItensCompra.getQuantidade(), 
             objItensCompra.getIdItensCompra());
    }

    public void excluir(ItensCompra objItensCompra) {
        String sql = "DELETE FROM itenscompra WHERE idItensCompra=?";
        save(sql, objItensCompra.getIdItensCompra());
    }
    
    public List<ItensCompra> buscarTodosItensCompras() {
        String sql = "SELECT * FROM itenscompra";
        return buscarTodos(sql, new ItensCompraRowMapper());
    }
    
    public ItensCompra buscarItensCompraPorId(int id) {
        String sql = "SELECT * FROM itenscompra WHERE idItensCompra=?";
        return buscarPorId(sql, new ItensCompraRowMapper(), id);
    }

    public List<ItensCompra> buscarItensPorCompra(int idCompra) {
        String sql = "SELECT * FROM itenscompra WHERE idCompra=" + idCompra;
        return buscarTodos(sql, new ItensCompraRowMapper());
    }
    
    private static class ItensCompraRowMapper implements RowMapper<ItensCompra> {
        private final CompraDao compraDao = new CompraDao();
        private final ProdutoDao produtoDao = new ProdutoDao();
        
        @Override
        public ItensCompra mapRow(ResultSet rs) throws SQLException {
            ItensCompra objItensCompra = new ItensCompra();
            objItensCompra.setIdItensCompra(rs.getInt("idItensCompra"));
            objItensCompra.setPreco(rs.getInt("preco"));
            objItensCompra.setQuantidade(rs.getInt("quantidade"));
            
            objItensCompra.setCompra(compraDao.buscarCompraPorId(rs.getInt("idCompra")));
            objItensCompra.setProduto(produtoDao.buscarProdutoPorId(rs.getInt("idProduto")));
            
            return objItensCompra;
        }
    }
    public void excluirPorCompra(int idCompra) {
    String sql = "DELETE FROM ItensCompra WHERE idCompra = ?";
    save(sql, idCompra);
}
    
}