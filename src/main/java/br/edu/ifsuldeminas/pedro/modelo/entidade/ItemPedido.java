package br.edu.ifsuldeminas.pedro.modelo.entidade;

/**
 *
 * @author 12986252621
 */
public class ItemPedido {
    private Integer idItem;
    private Integer quantidade;
    private Integer precoUnitario; // Tipo INT conforme solicitado
    
    private Pedido pedido = new Pedido();
    private Produto produto = new Produto();

    public Integer getIdItem() {
        return idItem;
    }

    public void setIdItem(Integer idItem) {
        this.idItem = idItem;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Integer getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(Integer precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }
}