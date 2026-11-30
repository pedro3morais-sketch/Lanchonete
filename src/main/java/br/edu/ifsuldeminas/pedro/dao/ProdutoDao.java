/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.pedro.dao;

import br.edu.ifsuldeminas.pedro.modelo.entidade.Produto;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author 12986252621
 */
public class ProdutoDao extends GenericoDAO<Produto>{
    public void salvar (Produto objProduto){
        String sql = "INSERT INTO Produto(nome, precoVenda, idCategoria, quantidadeEstoque) VALUES(?,?,?,?)";
        save(sql, objProduto.getNome(), objProduto.getPrecoVenda(), objProduto.getCategoria().getIdCategoria(), objProduto.getQuantidadeEstoque());
    }
    public void alterar(Produto objProduto){
        String sql= "UPDATE Produto SET nome=?, precoVenda=?, idCategoria=?, quantidadeEstoque=? WHERE idProduto=?";
        save(sql, objProduto.getNome(), objProduto.getPrecoVenda(), objProduto.getCategoria().getIdCategoria(), objProduto.getQuantidadeEstoque(), objProduto.getIdProduto());
    }
    public void excluir(Produto objProduto){
        String sql= "DELETE FROM Produto WHERE idProduto=?";
        save(sql, objProduto.getIdProduto());
    }
    
    public List<Produto> buscarTodosProdutos(){
        String sql = "SELECT * FROM Produto";
           return  buscarTodos(sql, new ProdutoRowMapper());
    }
    
    public Produto buscarProdutoPorId(int id){
        String sql = "SELECT * FROM Produto WHERE idProduto=?";
           return buscarPorId(sql, new ProdutoRowMapper(), id);
    }
    private static class ProdutoRowMapper implements RowMapper<Produto>{
        CategoriaDao categoriaDao = new CategoriaDao();
        @Override
        public Produto mapRow(ResultSet rs) throws SQLException {
           Produto objProduto = new Produto();
           objProduto.setIdProduto(rs.getInt("idProduto"));
           objProduto.setNome(rs.getString("nome"));
           objProduto.setPrecoVenda(rs.getInt("precoVenda"));
           objProduto.setQuantidadeEstoque(rs.getInt("quantidadeEstoque"));
           
           objProduto.setCategoria(categoriaDao.buscarCategoriaPorId(rs.getInt("idCategoria")));
           System.out.println("Mapeando o objeto "+objProduto.toString());
           return objProduto;
        }
        
    }
}