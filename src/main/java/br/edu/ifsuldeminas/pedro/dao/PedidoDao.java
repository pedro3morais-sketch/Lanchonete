package br.edu.ifsuldeminas.pedro.dao;

import br.edu.ifsuldeminas.pedro.modelo.entidade.Pedido;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PedidoDao extends GenericoDAO<Pedido> {

    public void salvar(Pedido objPedido) {
        String sql = "INSERT INTO pedidos(dataPedido, idCliente, idFuncionario, formaPagamento) VALUES(?,?,?,?)";
        save(sql, objPedido.getDataPedido(), objPedido.getCliente().getIdCliente(), objPedido.getFuncionario().getIdFuncionario(), objPedido.getFormaPagamento());
    }

    public void alterar(Pedido objPedido) {
        String sql = "UPDATE pedidos SET dataPedido=?, idCliente=?, idFuncionario=?, formaPagamento=? WHERE idPedido=?";
        save(sql, objPedido.getDataPedido(), objPedido.getCliente().getIdCliente(), objPedido.getFuncionario().getIdFuncionario(), objPedido.getFormaPagamento(), objPedido.getIdPedido());
    }

    public void excluir(Pedido objPedido) {
        // 1. Remove todos os itens vinculados ao pedido para evitar erro de chave estrangeira
        String sqlDeletarItens = "DELETE FROM itenspedido WHERE idPedido=?";
        save(sqlDeletarItens, objPedido.getIdPedido());

        // 2. Agora exclui o pedido com segurança
        String sqlDeletarPedido = "DELETE FROM pedidos WHERE idPedido=?";
        save(sqlDeletarPedido, objPedido.getIdPedido());
    }

    public List<Pedido> buscarTodosPedidos() {
        String sql = "SELECT * FROM pedidos";
        return buscarTodos(sql, new PedidoRowMapper());
    }

    public Pedido buscarPedidoPorId(int id) {
        String sql = "SELECT * FROM pedidos WHERE idPedido=?";
        return buscarPorId(sql, new PedidoRowMapper(), id);
    }

    private static class PedidoRowMapper implements RowMapper<Pedido> {
        ClienteDao clienteDao = new ClienteDao();
        FuncionarioDao funcionarioDao = new FuncionarioDao();

        @Override
        public Pedido mapRow(ResultSet rs) throws SQLException {
            Pedido objPedido = new Pedido();
            objPedido.setIdPedido(rs.getInt("idPedido"));
            objPedido.setDataPedido(rs.getString("dataPedido"));
            objPedido.setFormaPagamento(rs.getString("formaPagamento"));

            objPedido.setCliente(clienteDao.buscarClientePorId(rs.getInt("idCliente")));
            objPedido.setFuncionario(funcionarioDao.buscarFuncionarioPorId(rs.getInt("idFuncionario")));

            return objPedido;
        }
    }
}