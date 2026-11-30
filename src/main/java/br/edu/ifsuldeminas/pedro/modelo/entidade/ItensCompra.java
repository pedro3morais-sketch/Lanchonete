package br.edu.ifsuldeminas.pedro.modelo.entidade;

/**
 *
 * @author lucia
 */
public class ItensCompra {
    private Integer idItensCompra;
    private Integer preco;
    private Integer quantidade;
    
    private Compra compra = new Compra();
    private Produto produto = new Produto(); // Corrigido de Funcionario para Produto

    public Integer getIdItensCompra() {
        return idItensCompra;
    }

    public void setIdItensCompra(Integer idItensCompra) {
        this.idItensCompra = idItensCompra;
    }

    public Integer getPreco() {
        return preco;
    }

    public void setPreco(Integer preco) {
        this.preco = preco;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Compra getCompra() {
        return compra;
    }

    public void setCompra(Compra compra) {
        this.compra = compra;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }
}