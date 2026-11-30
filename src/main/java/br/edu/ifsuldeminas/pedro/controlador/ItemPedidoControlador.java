package br.edu.ifsuldeminas.pedro.controlador;

import br.edu.ifsuldeminas.pedro.dao.ItemPedidoDao;
import br.edu.ifsuldeminas.pedro.dao.PedidoDao;
import br.edu.ifsuldeminas.pedro.dao.ProdutoDao;
import br.edu.ifsuldeminas.pedro.modelo.entidade.ItemPedido;
import br.edu.ifsuldeminas.pedro.modelo.entidade.Pedido;
import br.edu.ifsuldeminas.pedro.modelo.entidade.Produto;
import br.edu.ifsuldeminas.pedro.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.USER_BASE + "/ItemPedidoControlador")
public class ItemPedidoControlador extends HttpServlet {
    
    private final ItemPedidoDao objItemPedidoDao = new ItemPedidoDao();
    private final PedidoDao objPedidoDao = new PedidoDao();
    private final ProdutoDao objProdutoDao = new ProdutoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String opcao = request.getParameter("opcao");
        
        if (opcao == null || opcao.trim().isEmpty()) {
            encaminharPagina(request, response);
            return;
        }
        
        try {
            switch (opcao) {
                case "carregarPedido":
                    encaminharPagina(request, response);
                    break;
                case "cadastrar": 
                    cadastrar(request, response);
                    break;
                case "enviarAlterar":
                    enviarAlterar(request, response);
                    break;
                case "executarAlterar":
                    executarAlterar(request, response);
                    break;
                case "enviarExcluir":
                    enviarExcluir(request, response);
                    break;
                case "executarExcluir":
                    executarExcluir(request, response);
                    break;
                case "cancelar":
                    cancelar(request, response);
                    break;
                default:
                    encaminharPagina(request, response);
                    break;
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            encaminharPagina(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String strPedido = request.getParameter("pedidoForm");
        String strProduto = request.getParameter("produtoForm");
        String strQuantidade = request.getParameter("quantidadeForm");

        if (isVazio(strPedido) || isVazio(strProduto)) {
            request.setAttribute("mensagem", "Selecione um pedido e um produto válidos!");
            encaminharPagina(request, response);
            return;
        }

        try {
            int idPedido = Integer.parseInt(strPedido.trim());
            int idProduto = Integer.parseInt(strProduto.trim());
            int quantidade = (!isVazio(strQuantidade)) ? Integer.parseInt(strQuantidade.trim()) : 1;

            Produto prodBanco = objProdutoDao.buscarProdutoPorId(idProduto);
            int precoVenda = (prodBanco != null) ? prodBanco.getPrecoVenda() : 0;

            ItemPedido objItem = new ItemPedido();
            objItem.setQuantidade(quantidade);
            objItem.setPrecoUnitario(precoVenda);
            
            Pedido ped = new Pedido();
            ped.setIdPedido(idPedido);
            objItem.setPedido(ped);
            
            Produto prod = new Produto();
            prod.setIdProduto(idProduto);
            objItem.setProduto(prod);
            
            objItemPedidoDao.salvar(objItem);
            request.setAttribute("mensagem", "Item adicionado ao pedido com sucesso!");
        } catch (Exception e) {
            request.setAttribute("mensagem", "Erro ao salvar o item do pedido.");
        }

        encaminharPagina(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idItem", request.getParameter("idItem"));
        request.setAttribute("quantidadeForm", request.getParameter("quantidadeForm"));
        request.setAttribute("precoUnitarioForm", request.getParameter("precoUnitarioForm"));
        request.setAttribute("pedidoForm", request.getParameter("pedidoForm"));
        request.setAttribute("produtoForm", request.getParameter("produtoForm"));
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados do item e clique em salvar");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            ItemPedido objItem = new ItemPedido();
            objItem.setIdItem(Integer.valueOf(request.getParameter("idItem")));
            objItem.setQuantidade(Integer.valueOf(request.getParameter("quantidadeForm")));
            
            String strPreco = request.getParameter("precoUnitarioForm");
            if (!isVazio(strPreco)) {
                objItem.setPrecoUnitario(Integer.valueOf(strPreco));
            }
            
            Pedido ped = new Pedido();
            ped.setIdPedido(Integer.valueOf(request.getParameter("pedidoForm")));
            objItem.setPedido(ped);
            
            Produto prod = new Produto();
            prod.setIdProduto(Integer.valueOf(request.getParameter("produtoForm")));
            objItem.setProduto(prod);
            
            objItemPedidoDao.alterar(objItem);
            request.setAttribute("mensagem", "Item do pedido alterado com sucesso!");
        } catch (Exception e) {
            request.setAttribute("mensagem", "Erro ao alterar o item do pedido.");
        }
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idItem", request.getParameter("idItem"));
        request.setAttribute("quantidadeForm", request.getParameter("quantidadeForm"));
        request.setAttribute("precoUnitarioForm", request.getParameter("precoUnitarioForm"));
        request.setAttribute("pedidoForm", request.getParameter("pedidoForm"));
        request.setAttribute("produtoForm", request.getParameter("produtoForm"));
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para confirmar a remoção");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idItemStr = request.getParameter("idItem");
        if (!isVazio(idItemStr)) {
            try {
                ItemPedido objItem = new ItemPedido();
                objItem.setIdItem(Integer.valueOf(idItemStr.trim()));
                
                objItemPedidoDao.excluir(objItem);
                request.setAttribute("mensagem", "Item removido com sucesso!");
            } catch (Exception e) {
                request.setAttribute("mensagem", "Erro ao remover item do pedido.");
            }
        } else {
            request.setAttribute("mensagem", "Selecione um item para remover!");
        }
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idItem", "");
        request.setAttribute("quantidadeForm", "");
        request.setAttribute("precoUnitarioForm", "");
        request.setAttribute("pedidoForm", "");
        request.setAttribute("produtoForm", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idPedidoStr = request.getParameter("pedidoForm");
        
        if (isVazio(idPedidoStr)) {
            Object idPedidoAttr = request.getAttribute("pedidoForm");
            if (idPedidoAttr != null) {
                idPedidoStr = idPedidoAttr.toString();
            }
        }

        if (!isVazio(idPedidoStr)) {
            try {
                int idPedido = Integer.parseInt(idPedidoStr.trim());
                List<ItemPedido> listaItemPedido = objItemPedidoDao.buscarItensPorPedido(idPedido);
                request.setAttribute("listaItemPedido", listaItemPedido);
                request.setAttribute("pedidoForm", idPedido);
            } catch (Exception e) {
                request.setAttribute("listaItemPedido", null);
                request.setAttribute("pedidoForm", "");
            }
        } else {
            request.setAttribute("listaItemPedido", null);
            request.setAttribute("pedidoForm", "");
        }
        
        List<Pedido> listaPedido = objPedidoDao.buscarTodosPedidos();
        request.setAttribute("listaPedido", listaPedido);
        
        List<Produto> listaProduto = objProdutoDao.buscarTodosProdutos();
        request.setAttribute("listaProduto", listaProduto);
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroItemPedido.jsp");
        dispatcher.forward(request, response);
    }

    private boolean isVazio(String str) {
        return str == null || str.trim().isEmpty() || "null".equalsIgnoreCase(str.trim());
    }
}