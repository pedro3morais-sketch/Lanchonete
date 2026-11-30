package br.edu.ifsuldeminas.pedro.dao;

import br.edu.ifsuldeminas.pedro.modelo.entidade.ItemPedido;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ItemPedidoDao extends GenericoDAO<ItemPedido> {

    public void salvar(ItemPedido objItem) {
        String sql = "INSERT INTO itenspedido(idPedido, idProduto, quantidade, precoUnitario) VALUES(?,?,?,?)";
        save(sql, objItem.getPedido().getIdPedido(), objItem.getProduto().getIdProduto(), objItem.getQuantidade(), objItem.getPrecoUnitario());
    }

    public void alterar(ItemPedido objItem) {
        String sql = "UPDATE itenspedido SET idPedido=?, idProduto=?, quantidade=?, precoUnitario=? WHERE idItem=?";
        save(sql, objItem.getPedido().getIdPedido(), objItem.getProduto().getIdProduto(), objItem.getQuantidade(), objItem.getPrecoUnitario(), objItem.getIdItem());
    }

    public void excluir(ItemPedido objItem) {
        String sql = "DELETE FROM itenspedido WHERE idItem=?";
        save(sql, objItem.getIdItem());
    }

    public List<ItemPedido> buscarTodosItens() {
        String sql = "SELECT * FROM itenspedido";
        return buscarTodos(sql, new ItemPedidoRowMapper());
    }

public List<ItemPedido> buscarItensPorPedido(int idPedido) {
    String sql = "SELECT * FROM itenspedido WHERE idPedido = " + idPedido;
    return buscarTodos(sql, new ItemPedidoRowMapper());
}

    public ItemPedido buscarItemPorId(int id) {
        String sql = "SELECT * FROM itenspedido WHERE idItem=?";
        return buscarPorId(sql, new ItemPedidoRowMapper(), id);
    }

    private static class ItemPedidoRowMapper implements RowMapper<ItemPedido> {
        PedidoDao pedidoDao = new PedidoDao();
        ProdutoDao produtoDao = new ProdutoDao();

        @Override
        public ItemPedido mapRow(ResultSet rs) throws SQLException {
            ItemPedido objItem = new ItemPedido();
            objItem.setIdItem(rs.getInt("idItem"));
            objItem.setQuantidade(rs.getInt("quantidade"));
            objItem.setPrecoUnitario(rs.getInt("precoUnitario"));

            objItem.setPedido(pedidoDao.buscarPedidoPorId(rs.getInt("idPedido")));
            objItem.setProduto(produtoDao.buscarProdutoPorId(rs.getInt("idProduto")));

            return objItem;
        }
    }
}